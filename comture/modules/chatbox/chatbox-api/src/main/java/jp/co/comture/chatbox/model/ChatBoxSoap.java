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

package jp.co.comture.chatbox.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;

/**
 * This class is used by SOAP remote services, specifically {@link jp.co.comture.chatbox.service.http.ChatBoxServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ChatBoxSoap implements Serializable {

	public static ChatBoxSoap toSoapModel(ChatBox model) {
		ChatBoxSoap soapModel = new ChatBoxSoap();

		soapModel.setId(model.getId());

		return soapModel;
	}

	public static ChatBoxSoap[] toSoapModels(ChatBox[] models) {
		ChatBoxSoap[] soapModels = new ChatBoxSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static ChatBoxSoap[][] toSoapModels(ChatBox[][] models) {
		ChatBoxSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new ChatBoxSoap[models.length][models[0].length];
		}
		else {
			soapModels = new ChatBoxSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static ChatBoxSoap[] toSoapModels(List<ChatBox> models) {
		List<ChatBoxSoap> soapModels = new ArrayList<ChatBoxSoap>(
			models.size());

		for (ChatBox model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new ChatBoxSoap[soapModels.size()]);
	}

	public ChatBoxSoap() {
	}

	public long getPrimaryKey() {
		return _id;
	}

	public void setPrimaryKey(long pk) {
		setId(pk);
	}

	public long getId() {
		return _id;
	}

	public void setId(long id) {
		_id = id;
	}

	private long _id;

}