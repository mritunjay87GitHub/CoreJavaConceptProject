package com.mks.learn.concept.customannotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * RetentionPolicy.CLASS— available to the compiler at compile-time and ignored by the JVM
 */
@Retention(RetentionPolicy.CLASS)
@Target(ElementType.METHOD)
public @interface init {
}
