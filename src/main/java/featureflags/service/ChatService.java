package featureflags.service;

import featureflags.event.BroadcastChatEvent;
import featureflags.event.PrivateChatEvent;
import featureflags.exception.NotAllowedException;
import featureflags.model.ChatMessage;
import featureflags.security.SecurityRoles;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import jakarta.security.enterprise.SecurityContext;

@ApplicationScoped
public class ChatService {

    @Inject
    private SecurityContext securityContext;

    @Inject
    @BroadcastChatEvent
    private Event<ChatMessage> broadcastEvent;

    @Inject
    @PrivateChatEvent
    private Event<ChatMessage> privateEvent;

    public void send(String recipient, String content) {
        if (!securityContext.isCallerInRole(SecurityRoles.ADMIN) && !securityContext.isCallerInRole(SecurityRoles.USER)) {
            throw new NotAllowedException();
        }
        String sender = securityContext.getCallerPrincipal().getName();
        if (recipient == null || recipient.isEmpty()) {
            broadcastEvent.fire(new ChatMessage(sender, null, content));
        } else {
            privateEvent.fire(new ChatMessage(sender, recipient, content));
        }
    }

}
