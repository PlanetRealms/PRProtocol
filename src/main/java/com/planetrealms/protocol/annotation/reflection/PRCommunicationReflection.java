package com.planetrealms.protocol.annotation.reflection;

import com.planetrealms.protocol.annotation.PRNotificationListener;
import com.planetrealms.protocol.annotation.PRRequestListener;
import com.planetrealms.protocol.communication.BackendBoundEvent;
import com.planetrealms.protocol.communication.BackendBoundRequest;
import com.planetrealms.protocol.communication.BackendCommunicator;
import com.planetrealms.protocol.communication.ForwardRequest;
import com.planetrealms.protocol.communication.Notification;
import com.planetrealms.protocol.communication.NotificationHandler;
import com.planetrealms.protocol.communication.ProxyBoundEvent;
import com.planetrealms.protocol.communication.ProxyBoundRequest;
import com.planetrealms.protocol.communication.ProxyCommunicator;
import com.planetrealms.protocol.communication.RemoteEvent;
import com.planetrealms.protocol.communication.Request;
import com.planetrealms.protocol.communication.RequestHandler;
import com.planetrealms.reflections.Reflections;
import com.planetrealms.reflections.scanners.Scanners;
import com.planetrealms.reflections.util.ClasspathHelper;
import com.planetrealms.reflections.util.ConfigurationBuilder;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Discovers inter-server handlers with the same classpath-scanning approach as
 * PRAnnotationsReflection, while keeping message routing and type checking explicit.
 * <p>
 * Call exactly once during startup AFTER managers are initialized but BEFORE
 * the communicator's startListening method.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@NotNullByDefault
public final class PRCommunicationReflection {

    public static void registerProxy(
        ClassLoader loader,
        String packageName,
        ProxyCommunicator communicator
    ) {
        final Reflections reflections = scan(loader, packageName);
        for (Class<?> handlerClass : sorted(reflections.getTypesAnnotatedWith(PRNotificationListener.class))) {
            final Class<? extends Notification> type = handlerClass.getAnnotation(PRNotificationListener.class).value();
            requireDirection(type, ProxyBoundEvent.class, handlerClass, "proxy notifications");
            final NotificationHandler<?> handler = create(handlerClass, NotificationHandler.class, type);
            registerProxyNotification(communicator, type, handler);
        }
        for (Class<?> handlerClass : sorted(reflections.getTypesAnnotatedWith(PRRequestListener.class))) {
            final Class<? extends Request<?>> type = handlerClass.getAnnotation(PRRequestListener.class).value();
            requireDirection(type, ProxyBoundRequest.class, handlerClass, "proxy requests");
            final RequestHandler<?, ?> handler = create(handlerClass, RequestHandler.class, type);
            registerProxyRequest(communicator, type, handler);
        }
    }

    public static void registerBackend(
        ClassLoader loader,
        String packageName,
        BackendCommunicator communicator
    ) {
        final Reflections reflections = scan(loader, packageName);
        for (Class<?> handlerClass : sorted(reflections.getTypesAnnotatedWith(PRNotificationListener.class))) {
            final Class<? extends Notification> type = handlerClass.getAnnotation(PRNotificationListener.class).value();
            final NotificationHandler<?> handler = create(handlerClass, NotificationHandler.class, type);
            if (RemoteEvent.class.isAssignableFrom(type)) {
                registerRemoteNotification(communicator, type, handler);
            } else if (BackendBoundEvent.class.isAssignableFrom(type)) {
                registerBackendNotification(communicator, type, handler);
            } else {
                throw wrongDirection(type, handlerClass, "backend notifications");
            }
        }
        for (Class<?> handlerClass : sorted(reflections.getTypesAnnotatedWith(PRRequestListener.class))) {
            final Class<? extends Request<?>> type = handlerClass.getAnnotation(PRRequestListener.class).value();
            final RequestHandler<?, ?> handler = create(handlerClass, RequestHandler.class, type);
            if (ForwardRequest.class.isAssignableFrom(type)) {
                registerForwardRequest(communicator, type, handler);
            } else if (BackendBoundRequest.class.isAssignableFrom(type)) {
                registerBackendRequest(communicator, type, handler);
            } else {
                throw wrongDirection(type, handlerClass, "backend requests");
            }
        }
    }

    private static Reflections scan(ClassLoader loader, String packageName) {
        return new Reflections(new ConfigurationBuilder()
            .setUrls(ClasspathHelper.forPackage(packageName, loader))
            .setClassLoaders(new ClassLoader[]{loader})
            .setScanners(Scanners.TypesAnnotated));
    }

    private static Set<Class<?>> sorted(Set<Class<?>> classes) {
        // Handlers are instantiated in deterministic order; the stream handles sorting.
        return new LinkedHashSet<>(
            classes.stream()
                .sorted(Comparator.comparing(Class::getName))
                .toList()
        );
    }

    private static void requireDirection(
        Class<?> messageType, Class<?> expected, Class<?> handlerClass, String side
    ) {
        if (!expected.isAssignableFrom(messageType))
            throw wrongDirection(messageType, handlerClass, side);
    }

    private static IllegalArgumentException wrongDirection(Class<?> messageType, Class<?> handlerClass, String side) {
        return new IllegalArgumentException(handlerClass.getName() + " cannot handle " + messageType.getName() + " on " + side);
    }

    private static <H> H create(Class<?> handlerClass, Class<H> contract, Class<?> declaredType) {
        if (handlerClass.isInterface() || Modifier.isAbstract(handlerClass.getModifiers()))
            throw new IllegalArgumentException("Communication handler must be concrete: " + handlerClass.getName());
        if (handlerClass.isAnnotationPresent(PRNotificationListener.class)
            && handlerClass.isAnnotationPresent(PRRequestListener.class))
            throw new IllegalArgumentException("Use exactly one communication annotation: " + handlerClass.getName());
        if (!contract.isAssignableFrom(handlerClass))
            throw new IllegalArgumentException(handlerClass.getName() + " must implement " + contract.getName());

        final ParameterizedType signature = contractSignature(handlerClass, contract);
        if (signature == null || !declaredType.equals(signature.getActualTypeArguments()[0])) {
            throw new IllegalArgumentException("Annotation type does not match " + contract.getSimpleName()
                + " generic argument on " + handlerClass.getName() + ": " + declaredType.getName());
        }
        if (contract == RequestHandler.class) {
            final Type actualResponse = signature.getActualTypeArguments()[1];
            final Type declaredResponse = declaredResponseType(declaredType);
            if (!actualResponse.equals(declaredResponse)) {
                throw new IllegalArgumentException("Request response type does not match the handler contract: "
                    + handlerClass.getName());
            }
        }

        try {
            return contract.cast(handlerClass.getDeclaredConstructor().newInstance());
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to create communication handler "
                + handlerClass.getName() + " (public no-argument constructor required)", e);
        }
    }

    /**
     * Concrete handlers should declare the typed handler interface directly.
     */
    private static @Nullable ParameterizedType contractSignature(Class<?> type, Class<?> contract) {
        for (Type implemented : type.getGenericInterfaces()) {
            if (implemented instanceof ParameterizedType pt && pt.getRawType() == contract)
                return pt;
        }
        return null;
    }

    /**
     * Requests in PRProtocol declare the response type as their direct superclass argument.
     */
    private static @Nullable Type declaredResponseType(Class<?> requestType) {
        final Type base = requestType.getGenericSuperclass();
        if (base instanceof ParameterizedType pt && pt.getRawType() instanceof Class<?> raw
            && Request.class.isAssignableFrom(raw)) {
            return pt.getActualTypeArguments()[0];
        }
        return null;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerProxyNotification(ProxyCommunicator bus, Class<?> type, NotificationHandler<?> handler) {
        bus.onFromBackend((Class) type, notification -> ((NotificationHandler) handler).handle(notification));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerProxyRequest(ProxyCommunicator bus, Class<?> type, RequestHandler<?, ?> handler) {
        bus.handleFromBackend((Class) type, request -> ((RequestHandler) handler).handle(request));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerRemoteNotification(BackendCommunicator bus, Class<?> type, NotificationHandler<?> handler) {
        bus.onRemote((Class) type, notification -> ((NotificationHandler) handler).handle(notification));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerBackendNotification(BackendCommunicator bus, Class<?> type, NotificationHandler<?> handler) {
        bus.onFromProxy((Class) type, notification -> ((NotificationHandler) handler).handle(notification));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerForwardRequest(BackendCommunicator bus, Class<?> type, RequestHandler<?, ?> handler) {
        bus.handleForward((Class) type, request -> ((RequestHandler) handler).handle(request));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerBackendRequest(BackendCommunicator bus, Class<?> type, RequestHandler<?, ?> handler) {
        bus.handleFromProxy((Class) type, request -> ((RequestHandler) handler).handle(request));
    }
}
