package com.planetrealms.protocol.annotation.reflection;

import com.google.gson.GsonBuilder;
import com.planetrealms.commons.utils.InitializeStatic;
import com.planetrealms.protocol.PRProtocolPlatform;
import com.planetrealms.protocol.annotation.PRCommand;
import com.planetrealms.protocol.annotation.PRJsonAdapter;
import com.planetrealms.protocol.annotation.PRListener;
import com.planetrealms.protocol.command.AbstractUsageCommandTree;
import com.planetrealms.reflections.Reflections;
import com.planetrealms.reflections.scanners.Scanners;
import com.planetrealms.reflections.util.ClasspathHelper;
import com.planetrealms.reflections.util.ConfigurationBuilder;
import dev.jorel.commandapi.ExecutableCommand;
import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNullByDefault;

import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Annotation scanning is retained only for local listeners, commands and JSON adapters.
 * Remote notification and request handlers use the typed communicator registration methods.
 */
@UtilityClass
@NotNullByDefault
public class PRAnnotationsReflection {

    public static <C> Map<Class<? extends C>, C> registerConfigs(
        ClassLoader classLoader,
        Class<C> configClazz,
        String packageName
    ) {
        final Reflections reflections = new Reflections(
            new ConfigurationBuilder()
                .setUrls(ClasspathHelper.forPackage(packageName, classLoader))
                .setClassLoaders(new ClassLoader[]{classLoader})
                .setScanners(Scanners.SubTypes)
        );

        return reflections.getSubTypesOf(configClazz).stream()
            .filter(clazz -> !clazz.isInterface() && !Modifier.isAbstract(clazz.getModifiers()) || !clazz.isRecord())
            .map(clazz -> InitializeStatic.initializeAll(clazz).stream()
                .filter(instance -> configClazz.isAssignableFrom(instance.getClass()))
                .map(instance -> (C) instance)
                .collect(Collectors.toMap(
                    instance -> (Class<? extends C>) instance.getClass(),
                    instance -> instance
                )))
            .flatMap(map -> map.entrySet().stream())
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public static Set<ExecutableCommand<?, ?>> registerCommands(
        ClassLoader classLoader,
        String packageName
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
        ClassLoader classLoader,
        String packageName,
        GsonBuilder builder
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

    /**
     * Automatic registration is deliberately limited to local Bukkit/Velocity listeners.
     */
    public static void registerListeners(PRProtocolPlatform plugin, String packageName) {
        final Reflections reflections = new Reflections(
            new ConfigurationBuilder()
                .setUrls(ClasspathHelper.forPackage(packageName, plugin.getClass().getClassLoader()))
                .setClassLoaders(new ClassLoader[]{plugin.getClass().getClassLoader()})
                .setScanners(Scanners.TypesAnnotated)
        );

        for (Class<?> clazz : reflections.getTypesAnnotatedWith(PRListener.class)) {
            try {
                plugin.registerListener(clazz.getDeclaredConstructor().newInstance());
            } catch (Exception e) {
                throw new RuntimeException("Failed to register listener: " + clazz.getName(), e);
            }
        }
    }
}
