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

package jp.co.comture.chatbot.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

import jp.co.comture.chatbot.model.Chat;

/**
 * The cache model class for representing Chat in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ChatCacheModel implements CacheModel<Chat>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof ChatCacheModel)) {
			return false;
		}

		ChatCacheModel chatCacheModel = (ChatCacheModel)object;

		if (chatId.equals(chatCacheModel.chatId)) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, chatId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(13);

		sb.append("{chatId=");
		sb.append(chatId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", title=");
		sb.append(title);
		sb.append(", sortNumber=");
		sb.append(sortNumber);
		sb.append(", createDate=");
		sb.append(createDate);
		sb.append(", modifiedDate=");
		sb.append(modifiedDate);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public Chat toEntityModel() {
		ChatImpl chatImpl = new ChatImpl();

		if (chatId == null) {
			chatImpl.setChatId("");
		}
		else {
			chatImpl.setChatId(chatId);
		}

		chatImpl.setUserId(userId);

		if (title == null) {
			chatImpl.setTitle("");
		}
		else {
			chatImpl.setTitle(title);
		}

		chatImpl.setSortNumber(sortNumber);

		if (createDate == Long.MIN_VALUE) {
			chatImpl.setCreateDate(null);
		}
		else {
			chatImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			chatImpl.setModifiedDate(null);
		}
		else {
			chatImpl.setModifiedDate(new Date(modifiedDate));
		}

		chatImpl.resetOriginalValues();

		return chatImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		chatId = objectInput.readUTF();

		userId = objectInput.readLong();
		title = objectInput.readUTF();

		sortNumber = objectInput.readInt();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (chatId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chatId);
		}

		objectOutput.writeLong(userId);

		if (title == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(title);
		}

		objectOutput.writeInt(sortNumber);
		objectOutput.writeLong(createDate);
		objectOutput.writeLong(modifiedDate);
	}

	public String chatId;
	public long userId;
	public String title;
	public int sortNumber;
	public long createDate;
	public long modifiedDate;

}