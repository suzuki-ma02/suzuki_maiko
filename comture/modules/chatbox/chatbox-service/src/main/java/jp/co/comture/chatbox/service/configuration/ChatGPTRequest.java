package jp.co.comture.chatbox.service.configuration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatGPTRequest {
    @JsonProperty("model")
    private String model;

    @JsonProperty("max_tokens")
    private int maxTokens = ChatGptConstant.MAX_TOKENS;

    @JsonProperty("temperature")
    private String temperature;

    @JsonProperty("messages")
    private List<Message> messages;
    
	public String getModel() {
		return model;
	}
    
    public void setModel(String model) {
		this.model = model;
	}
    
    public int getMaxTokens() {
		return maxTokens;
	}
    
    public void setMaxTokens(int maxTokens) {
		this.maxTokens = maxTokens;
	}
    
    public String getTemperature() {
		return temperature;
	}
    
    public void setTemperature(String temperature) {
		this.temperature = temperature;
	}
    
    public List<Message> getMessages() {
		return messages;
	}
    
    public void setMessages(List<Message> messages) {
		this.messages = messages;
	}
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Message {

        @JsonProperty("role")
        private String role = "user";

        @JsonProperty("content")
        private String content;
        
        public String getRole() {
    		return role;
    	}
        
        public void setRole(String role) {
    		this.role = role;
    	}
        
        public String getContent() {
    		return content;
    	}
        
        public void setContent(String content) {
    		this.content = content;
    	}

    	@Override
    	public String toString() {
    		return "Message [role=" + role + ", content=" + content + "]";
    	}
        
    }
    
    @Override
	public String toString() {
		return "ChatGPTRequest [model=" + model + ", maxTokens=" + maxTokens + ", temperature=" + temperature
				+ ", messages=" + messages + "]";
	}
}