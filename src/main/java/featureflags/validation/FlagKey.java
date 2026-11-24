package featureflags.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = FlagKeyValidator.class)
public @interface FlagKey {

    String message() default "{featureflags.validation.FlagKey.message}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
