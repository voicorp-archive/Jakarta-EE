package featureflags.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ChatMessage {

    private String from;

    private String to;

    private String content;

}
