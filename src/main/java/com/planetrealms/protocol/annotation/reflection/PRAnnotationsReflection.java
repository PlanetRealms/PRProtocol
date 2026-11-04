package com.planetrealms.protocol.annotation.reflection;

import com.google.gson.GsonBuilder;
import com.planetrealms.commons.utils.InitializeStatic;
import com.planetrealms.event.EventSubscriber;
import com.planetrealms.protocol.PRProtocolPlatform;
import com.planetrealms.protocol.annotation.PRCommand;
import com.planetrealms.protocol.annotation.PRJsonAdapter;
import com.planetrealms.protocol.annotation.PRListener;
import com.planetrealms.protocol.annotation.PRRemoteListener;
import com.planetrealms.protocol.command.AbstractUsageCommandTree;
import com.planetrealms.protocol.event.BackendBoundEvent;
import com.planetrealms.reflections.Reflections;
import com.planetrealms.reflections.scanners.Scanners;
import com.planetrealms.reflections.util.ClasspathHelper;
import com.planetrealms.reflections.util.ConfigurationBuilder;
import dev.jorel.commandapi.ExecutableCommand;
import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@UtilityClass
public class PRAnnotationsReflection {

    public static <C> @NotNull Map<@NotNull Class<? extends C>, @NotNull C> registerConfigs(
        @NotNull ClassLoader classLoader,
        @NotNull Class<C> configClazz,
        @NotNull String packageName
    ) {
        final Reflections reflections = new Reflections(
            new ConfigurationBuilder()
                .setUrls(ClasspathHelper.forPackage(packageName, classLoader))
                .setClassLoaders(new ClassLoader[]{classLoader})
                .setScanners(Scanners.SubTypes)
        );

        return reflections.getSubTypesOf(configClazz).stream()
            .filter(clazz -> !clazz.isInterface() && !Modifier.isAbstract(clazz.getModifiers()) || !clazz.isRecord())
            .map(clazz ->
                InitializeStatic.initializeAll(clazz).stream()
                    .filter(instance -> configClazz.isAssignableFrom(instance.getClass()))
                    .map(instance -> (C) instance)
                    .collect(
                        Collectors.toMap(
                            instance -> (Class<? extends C>) instance.getClass(),
                            instance -> instance
                        )
                    )
            )
            .flatMap(map -> map.entrySet().stream())
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public static @NotNull Set<@NotNull ExecutableCommand<?, ?>> registerCommands(
        @NotNull ClassLoader classLoader,
        @NotNull String packageName
    ) {
        final Reflections reflections = new Reflections(
            new ConfigurationBuilder()
                .setUrls(ClasspathHelper.forPackage(packageName, classLoader))
                .setClassLoaders(new ClassLoader[]{classLoader})
                .setScanners(Scanners.TypesAnnotated)
        );
        final Set<Class<?>> commandClasses = reflections.getTypesAnnotatedWith(PRCommand.class);
        final Set<ExecutableCommand<?, ?>> registeredCommands = new HashSet<>();

        for (Class<?> clazz : commandClasses) {
            try {
                ExecutableCommand<?, ?> command = (ExecutableCommand<?, ?>) clazz.getDeclaredConstructor().newInstance();
                if (command instanceof AbstractUsageCommandTree<?, ?, ?> tree)
                    tree.load();

                command.register();
                registeredCommands.add(command);
            } catch (Exception e) {
                throw new RuntimeException("Failed to register command: " + clazz.getName(), e);
            }
        }
        return registeredCommands;
    }

    public static void registerGsonAdapters(
        @NotNull ClassLoader classLoader,
        @NotNull String packageName,
        @NotNull GsonBuilder builder
    ) {
        final Reflections reflections = new Reflections(
            new ConfigurationBuilder()
                .setUrls(ClasspathHelper.forPackage(packageName, classLoader))
                .setClassLoaders(new ClassLoader[]{classLoader})
                .setScanners(Scanners.TypesAnnotated)
        );
        final Set<Class<?>> adapterClasses = reflections.getTypesAnnotatedWith(PRJsonAdapter.class);

        for (Class<?> clazz : adapterClasses) {
            try {
                PRJsonAdapter annotation = clazz.getAnnotation(PRJsonAdapter.class);
                final Object adapter = clazz.getDeclaredConstructor().newInstance();
                final boolean hierarchy = annotation.hierarchy();
                final Class<?> type = annotation.value();
                if (hierarchy)
                    builder.registerTypeHierarchyAdapter(type, adapter);
                else
                    builder.registerTypeAdapter(type, adapter);
            } catch (Exception e) {
                throw new RuntimeException("Failed to register Gson adapter: " + clazz.getName(), e);
            }
        }
    }

    public static void registerAllListeners(@NotNull PRProtocolPlatform plugin, @NotNull String packageName) {
        final Reflections reflections = new Reflections(
            new ConfigurationBuilder()
                .setUrls(ClasspathHelper.forPackage(packageName, plugin.getClass().getClassLoader()))
                .setClassLoaders(new ClassLoader[]{plugin.getClass().getClassLoader()})
                .setScanners(Scanners.TypesAnnotated)
        );
        // Get classes with either PRListener or PRProxyListener annotation
        final Set<Class<?>> listenerClasses = new HashSet<>();
        listenerClasses.addAll(reflections.getTypesAnnotatedWith(PRListener.class));
        listenerClasses.addAll(reflections.getTypesAnnotatedWith(PRRemoteListener.class));

        for (Class<?> clazz : listenerClasses) {
            try {
                Object instance = clazz.getDeclaredConstructor().newInstance();

                // Register as a velocity listener
                if (clazz.isAnnotationPresent(PRListener.class))
                    plugin.registerListener(instance);

                // Register as remote event subscriber if it has the PRProxyListener annotation and implements
                // EventSubscriber
                if (instance instanceof EventSubscriber<?, ?> subscriber
                    && clazz.isAnnotationPresent(PRRemoteListener.class)
                ) {
                    Class<?> eventType = clazz.getAnnotation(PRRemoteListener.class).value();
                    registerRemoteListener(plugin, eventType, subscriber);
                }
            } catch (Exception e) {
                throw new RuntimeException("Failed to register listener: " + clazz.getName(), e);
            }
        }
    }

    private static <E extends BackendBoundEvent, R> void registerRemoteListener(
        PRProtocolPlatform plugin,
        @NotNull Class<?> eventType,
        @NotNull EventSubscriber<?, ?> subscriber
    ) {
        plugin.registerRemoteListener((Class<E>) eventType, (EventSubscriber<E, R>) subscriber);
    }
}
