package com.mks.learn.concept.customannotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * RetentionPolicy.RUNTIME— available to the JVM
 */
@Retention(RetentionPolicy.RUNTIME)
/**
 * ElementType.TYPE indicate class level annotation
 */
@Target(ElementType.TYPE)
public @interface JsonSerializable {

}

