package featureflags.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FlagKeyValidator implements ConstraintValidator<FlagKey, String> {

    @Override
    public boolean isValid(String key, ConstraintValidatorContext context) {
        return key == null || key.isBlank() || key.matches("[a-z0-9]+(-[a-z0-9]+)*");
    }

}
