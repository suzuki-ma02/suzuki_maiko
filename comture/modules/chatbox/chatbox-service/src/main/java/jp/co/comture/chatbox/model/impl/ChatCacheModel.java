/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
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

import jp.co.comture.chatbox.model.Chat;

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
		StringBundler sb = new StringBundler(11);

		sb.append("{chatId=");
		sb.append(chatId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", title=");
		sb.append(title);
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

		objectOutput.writeLong(createDate);
		objectOutput.writeLong(modifiedDate);
	}

	public String chatId;
	public long userId;
	public String title;
	public long createDate;
	public long modifiedDate;

}