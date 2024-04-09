package jp.co.comture.chatbot.model.customize;

import java.util.Date;

public class ReturnChat {
	private String chatId;
	private String title;
	private int sortNumber;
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
	public void setSortNumber(int sortNumber) {
		this.sortNumber = sortNumber;
	}
	public int getSortNumber() {
		return sortNumber;
	}
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public Date getModifiedDate() {
		return modifiedDate;
	}
}
