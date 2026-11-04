package com.planetrealms.protocol.annotation;

import com.planetrealms.protocol.communication.Request;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Discovers a point-to-point inter-server request handler at startup. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface PRRequestListener {
    Class<? extends Request<?>> value();
}
