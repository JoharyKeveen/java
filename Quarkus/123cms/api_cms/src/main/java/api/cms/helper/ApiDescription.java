package api.cms.helper;

import java.lang.annotation.*;


@Target({ElementType.PARAMETER, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ApiDescription {
    String value() default "";
}

