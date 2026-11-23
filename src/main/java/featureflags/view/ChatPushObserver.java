package featureflags.view;

import featureflags.event.BroadcastChatEvent;
import featureflags.event.PrivateChatEvent;
import featureflags.model.ChatMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.faces.push.Push;
import jakarta.faces.push.PushContext;
import jakarta.inject.Inject;

import java.util.Set;

@ApplicationScoped
public class ChatPushObserver {

    @Inject
    @Push(channel = "broadcastChannel")
    private PushContext broadcastChannel;

    @Inject
    @Push(channel = "userChannel")
    private PushContext userChannel;

    public void onBroadcast(@Observes @BroadcastChatEvent ChatMessage message) {
        broadcastChannel.send(message);
    }

    public void onPrivate(@Observes @PrivateChatEvent ChatMessage message) {
        userChannel.send(message, Set.of(message.getFrom(), message.getTo()));
    }

}
