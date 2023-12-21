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

package jp.co.comture.chatbox.service.impl;

import com.liferay.portal.aop.AopService;

import java.util.Date;
import java.util.UUID;

import org.osgi.service.component.annotations.Component;

import jp.co.comture.chatbox.model.Chat;
import jp.co.comture.chatbox.service.base.ChatLocalServiceBaseImpl;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=jp.co.comture.chatbox.model.Chat",
	service = AopService.class
)
public class ChatLocalServiceImpl extends ChatLocalServiceBaseImpl {
	@Override
	public String addChat(long userId, String title) {
		String chatId = UUID.randomUUID().toString();
		Chat chat = this.createChat(chatId);
		chat.setUserId(userId);
		chat.setTitle(title);
		chat.setCreateDate(new Date());
		
		return this.addChat(chat).getChatId();
	}
}