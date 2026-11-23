package featureflags.view;

import featureflags.service.ChatService;
import featureflags.service.UserService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Named
@RequestScoped
public class ChatView {

    @Inject
    private ChatService chatService;

    @Inject
    private UserService userService;

    @Getter
    @Setter
    private String recipient;

    @Getter
    @Setter
    private String content;

    private List<String> recipients;

    public List<String> getRecipients() {
        if (recipients == null) {
            recipients = userService.findOtherLogins();
        }
        return recipients;
    }

    public void sendAction() {
        chatService.send(recipient, content);
        content = null;
    }

}
