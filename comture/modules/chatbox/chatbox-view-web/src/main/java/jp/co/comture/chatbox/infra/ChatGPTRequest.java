package jp.co.comture.chatbox.infra;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatGPTRequest {
    @JsonProperty("model")
    private String model = "gpt-3.5-turbo";

    @JsonProperty("max_tokens")
    private int maxTokens = 700;

    @JsonProperty("temperature")
    private String temperature;

    @JsonProperty("messages")
    private List<Message> messages;

}
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
class Message {

    @JsonProperty("role")
    private String role = "user";

    @JsonProperty("content")
    private String content;
}
