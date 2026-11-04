package com.planetrealms.protocol.annotation;

import com.planetrealms.protocol.communication.Notification;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Discovers a one-way inter-server notification handler at startup. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface PRNotificationListener {
    Class<? extends Notification> value();
}
