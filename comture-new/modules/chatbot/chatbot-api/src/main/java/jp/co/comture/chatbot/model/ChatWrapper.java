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
 * This class is a wrapper for {@link Chat}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Chat
 * @generated
 */
public class ChatWrapper
	extends BaseModelWrapper<Chat> implements Chat, ModelWrapper<Chat> {

	public ChatWrapper(Chat chat) {
		super(chat);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("chatId", getChatId());
		attributes.put("userId", getUserId());
		attributes.put("title", getTitle());
		attributes.put("sortNumber", getSortNumber());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String chatId = (String)attributes.get("chatId");

		if (chatId != null) {
			setChatId(chatId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		String title = (String)attributes.get("title");

		if (title != null) {
			setTitle(title);
		}

		Integer sortNumber = (Integer)attributes.get("sortNumber");

		if (sortNumber != null) {
			setSortNumber(sortNumber);
		}

		Date createDate = (Date)attributes.get("createDate");

		if (createDate != null) {
			setCreateDate(createDate);
		}

		Date modifiedDate = (Date)attributes.get("modifiedDate");

		if (modifiedDate != null) {
			setModifiedDate(modifiedDate);
		}
	}

	@Override
	public Chat cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the chat ID of this chat.
	 *
	 * @return the chat ID of this chat
	 */
	@Override
	public String getChatId() {
		return model.getChatId();
	}

	/**
	 * Returns the create date of this chat.
	 *
	 * @return the create date of this chat
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the modified date of this chat.
	 *
	 * @return the modified date of this chat
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the primary key of this chat.
	 *
	 * @return the primary key of this chat
	 */
	@Override
	public String getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the sort number of this chat.
	 *
	 * @return the sort number of this chat
	 */
	@Override
	public int getSortNumber() {
		return model.getSortNumber();
	}

	/**
	 * Returns the title of this chat.
	 *
	 * @return the title of this chat
	 */
	@Override
	public String getTitle() {
		return model.getTitle();
	}

	/**
	 * Returns the user ID of this chat.
	 *
	 * @return the user ID of this chat
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user uuid of this chat.
	 *
	 * @return the user uuid of this chat
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the chat ID of this chat.
	 *
	 * @param chatId the chat ID of this chat
	 */
	@Override
	public void setChatId(String chatId) {
		model.setChatId(chatId);
	}

	/**
	 * Sets the create date of this chat.
	 *
	 * @param createDate the create date of this chat
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the modified date of this chat.
	 *
	 * @param modifiedDate the modified date of this chat
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the primary key of this chat.
	 *
	 * @param primaryKey the primary key of this chat
	 */
	@Override
	public void setPrimaryKey(String primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the sort number of this chat.
	 *
	 * @param sortNumber the sort number of this chat
	 */
	@Override
	public void setSortNumber(int sortNumber) {
		model.setSortNumber(sortNumber);
	}

	/**
	 * Sets the title of this chat.
	 *
	 * @param title the title of this chat
	 */
	@Override
	public void setTitle(String title) {
		model.setTitle(title);
	}

	/**
	 * Sets the user ID of this chat.
	 *
	 * @param userId the user ID of this chat
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user uuid of this chat.
	 *
	 * @param userUuid the user uuid of this chat
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	protected ChatWrapper wrap(Chat chat) {
		return new ChatWrapper(chat);
	}

}