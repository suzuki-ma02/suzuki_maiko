/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package jp.co.comture.chatbot.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link Message}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Message
 * @generated
 */
public class MessageWrapper
	extends BaseModelWrapper<Message>
	implements Message, ModelWrapper<Message> {

	public MessageWrapper(Message message) {
		super(message);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("messageId", getMessageId());
		attributes.put("openAiMessageId", getOpenAiMessageId());
		attributes.put("chatId", getChatId());
		attributes.put("isBot", getIsBot());
		attributes.put("content", getContent());
		attributes.put("token", getToken());
		attributes.put("createDate", getCreateDate());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String messageId = (String)attributes.get("messageId");

		if (messageId != null) {
			setMessageId(messageId);
		}

		String openAiMessageId = (String)attributes.get("openAiMessageId");

		if (openAiMessageId != null) {
			setOpenAiMessageId(openAiMessageId);
		}

		String chatId = (String)attributes.get("chatId");

		if (chatId != null) {
			setChatId(chatId);
		}

		Boolean isBot = (Boolean)attributes.get("isBot");

		if (isBot != null) {
			setIsBot(isBot);
		}

		String content = (String)attributes.get("content");

		if (content != null) {
			setContent(content);
		}

		Double token = (Double)attributes.get("token");

		if (token != null) {
			setToken(token);
		}

		Date createDate = (Date)attributes.get("createDate");

		if (createDate != null) {
			setCreateDate(createDate);
		}
	}

	@Override
	public Message cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the chat ID of this message.
	 *
	 * @return the chat ID of this message
	 */
	@Override
	public String getChatId() {
		return model.getChatId();
	}

	/**
	 * Returns the content of this message.
	 *
	 * @return the content of this message
	 */
	@Override
	public String getContent() {
		return model.getContent();
	}

	/**
	 * Returns the create date of this message.
	 *
	 * @return the create date of this message
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the is bot of this message.
	 *
	 * @return the is bot of this message
	 */
	@Override
	public Boolean getIsBot() {
		return model.getIsBot();
	}

	/**
	 * Returns the message ID of this message.
	 *
	 * @return the message ID of this message
	 */
	@Override
	public String getMessageId() {
		return model.getMessageId();
	}

	/**
	 * Returns the open ai message ID of this message.
	 *
	 * @return the open ai message ID of this message
	 */
	@Override
	public String getOpenAiMessageId() {
		return model.getOpenAiMessageId();
	}

	/**
	 * Returns the primary key of this message.
	 *
	 * @return the primary key of this message
	 */
	@Override
	public String getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the token of this message.
	 *
	 * @return the token of this message
	 */
	@Override
	public double getToken() {
		return model.getToken();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the chat ID of this message.
	 *
	 * @param chatId the chat ID of this message
	 */
	@Override
	public void setChatId(String chatId) {
		model.setChatId(chatId);
	}

	/**
	 * Sets the content of this message.
	 *
	 * @param content the content of this message
	 */
	@Override
	public void setContent(String content) {
		model.setContent(content);
	}

	/**
	 * Sets the create date of this message.
	 *
	 * @param createDate the create date of this message
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the is bot of this message.
	 *
	 * @param isBot the is bot of this message
	 */
	@Override
	public void setIsBot(Boolean isBot) {
		model.setIsBot(isBot);
	}

	/**
	 * Sets the message ID of this message.
	 *
	 * @param messageId the message ID of this message
	 */
	@Override
	public void setMessageId(String messageId) {
		model.setMessageId(messageId);
	}

	/**
	 * Sets the open ai message ID of this message.
	 *
	 * @param openAiMessageId the open ai message ID of this message
	 */
	@Override
	public void setOpenAiMessageId(String openAiMessageId) {
		model.setOpenAiMessageId(openAiMessageId);
	}

	/**
	 * Sets the primary key of this message.
	 *
	 * @param primaryKey the primary key of this message
	 */
	@Override
	public void setPrimaryKey(String primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the token of this message.
	 *
	 * @param token the token of this message
	 */
	@Override
	public void setToken(double token) {
		model.setToken(token);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	protected MessageWrapper wrap(Message message) {
		return new MessageWrapper(message);
	}

}