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

package jp.co.comture.chatbox.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

import jp.co.comture.chatbox.model.Message;

/**
 * The cache model class for representing Message in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class MessageCacheModel implements CacheModel<Message>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof MessageCacheModel)) {
			return false;
		}

		MessageCacheModel messageCacheModel = (MessageCacheModel)object;

		if (messageId.equals(messageCacheModel.messageId)) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, messageId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(15);

		sb.append("{messageId=");
		sb.append(messageId);
		sb.append(", openAiMessageId=");
		sb.append(openAiMessageId);
		sb.append(", chatId=");
		sb.append(chatId);
		sb.append(", isBot=");
		sb.append(isBot);
		sb.append(", content=");
		sb.append(content);
		sb.append(", token=");
		sb.append(token);
		sb.append(", createDate=");
		sb.append(createDate);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public Message toEntityModel() {
		MessageImpl messageImpl = new MessageImpl();

		if (messageId == null) {
			messageImpl.setMessageId("");
		}
		else {
			messageImpl.setMessageId(messageId);
		}

		if (openAiMessageId == null) {
			messageImpl.setOpenAiMessageId("");
		}
		else {
			messageImpl.setOpenAiMessageId(openAiMessageId);
		}

		if (chatId == null) {
			messageImpl.setChatId("");
		}
		else {
			messageImpl.setChatId(chatId);
		}

		messageImpl.setIsBot(isBot);

		if (content == null) {
			messageImpl.setContent("");
		}
		else {
			messageImpl.setContent(content);
		}

		messageImpl.setToken(token);

		if (createDate == Long.MIN_VALUE) {
			messageImpl.setCreateDate(null);
		}
		else {
			messageImpl.setCreateDate(new Date(createDate));
		}

		messageImpl.resetOriginalValues();

		return messageImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		messageId = objectInput.readUTF();
		openAiMessageId = objectInput.readUTF();
		chatId = objectInput.readUTF();

		isBot = objectInput.readBoolean();
		content = objectInput.readUTF();

		token = objectInput.readDouble();
		createDate = objectInput.readLong();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (messageId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(messageId);
		}

		if (openAiMessageId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(openAiMessageId);
		}

		if (chatId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chatId);
		}

		objectOutput.writeBoolean(isBot);

		if (content == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(content);
		}

		objectOutput.writeDouble(token);
		objectOutput.writeLong(createDate);
	}

	public String messageId;
	public String openAiMessageId;
	public String chatId;
	public boolean isBot;
	public String content;
	public double token;
	public long createDate;

}