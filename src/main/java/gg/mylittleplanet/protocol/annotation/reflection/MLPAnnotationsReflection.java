package gg.mylittleplanet.protocol.annotation.reflection;

import com.google.gson.GsonBuilder;
import dev.jorel.commandapi.ExecutableCommand;
import gg.mylittleplanet.commons.utils.InitializeStatic;
import gg.mylittleplanet.event.EventSubscriber;
import gg.mylittleplanet.protocol.MLPProtocolPlatform;
import gg.mylittleplanet.protocol.annotation.MLPCommand;
import gg.mylittleplanet.protocol.annotation.MLPJsonAdapter;
import gg.mylittleplanet.protocol.annotation.MLPListener;
import gg.mylittleplanet.protocol.annotation.MLPRemoteListener;
import gg.mylittleplanet.protocol.command.AbstractUsageCommandTree;
import gg.mylittleplanet.protocol.event.ProtocolEvent;
import gg.mylittleplanet.reflections.Reflections;
import gg.mylittleplanet.reflections.scanners.Scanners;
import gg.mylittleplanet.reflections.util.ClasspathHelper;
import gg.mylittleplanet.reflections.util.ConfigurationBuilder;
import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;
<<<<<<< dev_l3st4t
=======

>>>>>>> main
import java.lang.reflect.Modifier;
import java.util.*;
import java.util.stream.Collectors;


@UtilityClass
public class MLPAnnotationsReflection {

    public static <C> @NotNull Map<@NotNull Class<? extends C>, @NotNull C> registerConfigs(@NotNull ClassLoader classLoader, @NotNull Class<C> configClazz, @NotNull String packageName) {
        final Reflections reflections = new Reflections(
                new ConfigurationBuilder()
                        .setUrls(ClasspathHelper.forPackage(packageName, classLoader))
                        .setClassLoaders(new ClassLoader[]{classLoader})
                        .setScanners(Scanners.SubTypes)
        );

        return reflections.getSubTypesOf(configClazz)
                .stream()
                .filter(clazz -> !clazz.isInterface() && !Modifier.isAbstract(clazz.getModifiers()) || !clazz.isRecord())
                .map(clazz -> InitializeStatic.initializeAll(clazz).stream()
                        .filter(instance -> configClazz.isAssignableFrom(instance.getClass()))
                        .map(instance -> (C) instance)
                        .collect(Collectors.toMap(
                                instance -> (Class<? extends C>) instance.getClass(),
                                instance -> instance
                        ))
                )
                .flatMap(map -> map.entrySet().stream())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public static @NotNull Set<@NotNull ExecutableCommand<?, ?>> registerCommands(@NotNull ClassLoader classLoader, @NotNull String packageName) {
        final Reflections reflections = new Reflections(
                new ConfigurationBuilder()
                        .setUrls(ClasspathHelper.forPackage(packageName, classLoader))
                        .setClassLoaders(new ClassLoader[]{classLoader})
                        .setScanners(Scanners.TypesAnnotated)
        );
        final Set<Class<?>> commandClasses = reflections.getTypesAnnotatedWith(MLPCommand.class);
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

    public static void registerGsonAdapters(@NotNull ClassLoader classLoader, @NotNull String packageName, @NotNull GsonBuilder builder) {
        final Reflections reflections = new Reflections(
                new ConfigurationBuilder()
                        .setUrls(ClasspathHelper.forPackage(packageName, classLoader))
                        .setClassLoaders(new ClassLoader[]{classLoader})
                        .setScanners(Scanners.TypesAnnotated)
        );
        final Set<Class<?>> adapterClasses = reflections.getTypesAnnotatedWith(MLPJsonAdapter.class);

        for (Class<?> clazz : adapterClasses) {
            try {
                MLPJsonAdapter annotation = clazz.getAnnotation(MLPJsonAdapter.class);
                final Object adapter = clazz.getDeclaredConstructor().newInstance();
                final boolean hierarchy = annotation.hierarchy();
                final Class<?> type = annotation.value();
                if (hierarchy)
                    builder.registerTypeHierarchyAdapter(type, adapter);
                else builder.registerTypeAdapter(type, adapter);
            } catch (Exception e) {
                throw new RuntimeException("Failed to register Gson adapter: " + clazz.getName(), e);
            }
        }
    }

    public static void registerAllListeners(@NotNull MLPProtocolPlatform plugin, @NotNull String packageName) {
        final Reflections reflections = new Reflections(
                new ConfigurationBuilder()
                        .setUrls(ClasspathHelper.forPackage(packageName, plugin.getClass().getClassLoader()))
                        .setClassLoaders(new ClassLoader[]{plugin.getClass().getClassLoader()})
                        .setScanners(Scanners.TypesAnnotated)
        );
        // Get classes with either MLPListener or MLPProxyListener annotation
        final Set<Class<?>> listenerClasses = new HashSet<>();
        listenerClasses.addAll(reflections.getTypesAnnotatedWith(MLPListener.class));
        listenerClasses.addAll(reflections.getTypesAnnotatedWith(MLPRemoteListener.class));

        for (Class<?> clazz : listenerClasses) {
            try {
                Object instance = clazz.getDeclaredConstructor().newInstance();

                // Register as a velocity listener
                if (clazz.isAnnotationPresent(MLPListener.class))
                    plugin.registerListener(instance);

                // Register as remote event subscriber if it has the MLPProxyListener annotation and implements EventSubscriber
                if (instance instanceof EventSubscriber<?, ?> subscriber && clazz.isAnnotationPresent(MLPRemoteListener.class)) {
                    Class<?> eventType = clazz.getAnnotation(MLPRemoteListener.class).value();
                    registerRemoteListener(plugin, eventType, subscriber);
                }
            } catch (Exception e) {
                throw new RuntimeException("Failed to register listener: " + clazz.getName(), e);
            }
        }
    }

    private static <E extends ProtocolEvent, R extends ProtocolEvent> void registerRemoteListener(MLPProtocolPlatform plugin, @NotNull Class<?> eventType, @NotNull EventSubscriber<?, ?> subscriber) {
        plugin.registerRemoteListener((Class<E>) eventType, (EventSubscriber<E, R>) subscriber);
    }
}