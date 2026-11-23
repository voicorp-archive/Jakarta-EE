package featureflags.interceptor;

import featureflags.model.FeatureFlag;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.security.enterprise.SecurityContext;

import java.util.UUID;
import java.util.logging.Logger;

@Interceptor
@LogOperation
@Priority(Interceptor.Priority.APPLICATION)
public class LogOperationInterceptor {

    private static final Logger LOGGER = Logger.getLogger(LogOperationInterceptor.class.getName());

    @Inject
    private SecurityContext securityContext;

    @AroundInvoke
    public Object log(InvocationContext context) throws Exception {
        Object result = context.proceed();
        String operation = context.getInterceptorBinding(LogOperation.class).value();
        LOGGER.info("User %s: %s flag %s".formatted(
                securityContext.getCallerPrincipal().getName(), operation, resourceId(context.getParameters()[0])));
        return result;
    }

    private static UUID resourceId(Object parameter) {
        if (parameter instanceof FeatureFlag flag) {
            return flag.getId();
        }
        return (UUID) parameter;
    }

}
