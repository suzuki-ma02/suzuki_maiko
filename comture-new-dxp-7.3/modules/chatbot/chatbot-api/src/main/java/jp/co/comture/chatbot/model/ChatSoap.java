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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * This class is used by SOAP remote services, specifically {@link jp.co.comture.chatbot.service.http.ChatServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ChatSoap implements Serializable {

	public static ChatSoap toSoapModel(Chat model) {
		ChatSoap soapModel = new ChatSoap();

		soapModel.setChatId(model.getChatId());
		soapModel.setUserId(model.getUserId());
		soapModel.setTitle(model.getTitle());
		soapModel.setSortNumber(model.getSortNumber());
		soapModel.setCreateDate(model.getCreateDate());
		soapModel.setModifiedDate(model.getModifiedDate());

		return soapModel;
	}

	public static ChatSoap[] toSoapModels(Chat[] models) {
		ChatSoap[] soapModels = new ChatSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static ChatSoap[][] toSoapModels(Chat[][] models) {
		ChatSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new ChatSoap[models.length][models[0].length];
		}
		else {
			soapModels = new ChatSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static ChatSoap[] toSoapModels(List<Chat> models) {
		List<ChatSoap> soapModels = new ArrayList<ChatSoap>(models.size());

		for (Chat model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new ChatSoap[soapModels.size()]);
	}

	public ChatSoap() {
	}

	public String getPrimaryKey() {
		return _chatId;
	}

	public void setPrimaryKey(String pk) {
		setChatId(pk);
	}

	public String getChatId() {
		return _chatId;
	}

	public void setChatId(String chatId) {
		_chatId = chatId;
	}

	public long getUserId() {
		return _userId;
	}

	public void setUserId(long userId) {
		_userId = userId;
	}

	public String getTitle() {
		return _title;
	}

	public void setTitle(String title) {
		_title = title;
	}

	public int getSortNumber() {
		return _sortNumber;
	}

	public void setSortNumber(int sortNumber) {
		_sortNumber = sortNumber;
	}

	public Date getCreateDate() {
		return _createDate;
	}

	public void setCreateDate(Date createDate) {
		_createDate = createDate;
	}

	public Date getModifiedDate() {
		return _modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		_modifiedDate = modifiedDate;
	}

	private String _chatId;
	private long _userId;
	private String _title;
	private int _sortNumber;
	private Date _createDate;
	private Date _modifiedDate;

}