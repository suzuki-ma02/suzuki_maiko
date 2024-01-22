package jp.co.comture.chatbox.model.customize;

public class ReturnMessage {
	private boolean isBot;
	private String content;
	
	public void setIsBot(boolean isBot) {
		this.isBot = isBot;
	}
	public boolean getIsBot() {
		return isBot;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getContent() {
		return content;
	}
}
