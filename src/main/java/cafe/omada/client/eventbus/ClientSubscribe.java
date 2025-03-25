package cafe.omada.client.eventbus;

import java.lang.annotation.ElementType;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)	
@Retention(RetentionPolicy.RUNTIME)

public @interface ClientSubscribe {
    boolean lambda() default false;
}
/**
 * ClientSubscribe Annotation.
 * <p>
 * This annotation is used to subscribe methods to events in the Haiku event bus system. It allows
 * targeting only methods to avoid misplacement. It is annotated with @Retention to let JVM know
 * that this annotation should be kept at runtime. Default retention policy is RUNTIME.
 * <p>
 * This annotation has an attribute 'lambda'. Its default value is 'false'. This attribute
 * indicates whether the annotated method is a lambda function or not.
 * <p>
 * Note: For this annotation to work correctly, it needs to be processed by the Nulled EventBus
 * system. This processing includes reflective operations that could affect the performance of
 * your application if used inappropriately.
 */
