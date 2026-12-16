/*
 * Copyright 2026 Elara contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.atpfivt.elara.api;

import static org.apiguardian.api.API.Status.EXPERIMENTAL;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.apiguardian.api.API;

/**
 * Skips the named variant for one comparison test method or every test in a comparison class.
 * The skip applies to every argument set and repetition. If both the class and method skip the same variant,
 * the method supplies the reason. Use {@link SkipMarker} to declare a type-safe annotation for a variant enum.
 *
 * <pre>{@code
 * @Skip("ORACLE")
 * @Skip(value = "MYSQL", description = "this type is buggy in MySQL")
 * }</pre>
 */
@API(status = EXPERIMENTAL, since = "0.1")
@SkipMarker
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Repeatable(Skip.List.class)
public @interface Skip {

    /**
     * Name of the variant enum constant to skip. An unknown name invalidates the annotated class or method.
     *
     * @return the constant name
     */
    String value();

    /**
     * Reported as the skip reason; when blank, the reason is "skipped by @Skip".
     *
     * @return the reason, or an empty string
     */
    String description() default "";

    /** Holds repeated {@code @Skip} annotations; the compiler writes it, not the test author. */
    @Target({ElementType.TYPE, ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    @interface List {
        /**
         * The repeated annotations.
         *
         * @return the skips
         */
        Skip[] value();
    }
}
