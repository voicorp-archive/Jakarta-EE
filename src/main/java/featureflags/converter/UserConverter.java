package featureflags.converter;

import featureflags.model.User;
import featureflags.service.UserService;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

import java.util.UUID;

@Dependent
@FacesConverter(forClass = User.class, managed = true)
public class UserConverter implements Converter<User> {

    @Inject
    private UserService userService;

    @Override
    public User getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return userService.find(UUID.fromString(value));
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, User value) {
        if (value == null) {
            return "";
        }
        return value.getId().toString();
    }

}
