package jp.co.comture.chatbox.model.customize;

import java.util.Date;

public class ReturnChat {
	private String chatId;
	private String title;
	private Date modifiedDate;
	
	public void setChatId(String chatId) {
		this.chatId = chatId;
	}
	public String getChatId() {
		return chatId;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getTitle() {
		return title;
	}
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public Date getModifiedDate() {
		return modifiedDate;
	}
}
