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
import org.osgi.service.component.annotations.Reference;

import jp.co.comture.chatbox.model.Chat;
import jp.co.comture.chatbox.model.Message;
import jp.co.comture.chatbox.service.ChatLocalService;
import jp.co.comture.chatbox.service.base.MessageLocalServiceBaseImpl;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=jp.co.comture.chatbox.model.Message",
	service = AopService.class
)
public class MessageLocalServiceImpl extends MessageLocalServiceBaseImpl {
	@Reference
	protected ChatLocalService chatLocalService;
	
	@Override
	public String addMessage(String chatId, String openAiMessageId, boolean isBot, String content, double token) {
		String messageId = UUID.randomUUID().toString();
		Message message = this.createMessage(messageId);
		message.setChatId(chatId);
		message.setOpenAiMessageId(openAiMessageId);
		message.setIsBot(isBot);
		message.setContent(content);
		message.setToken(token);
		message.setCreateDate(new Date());
		
		Chat chat = chatLocalService.fetchChat(chatId);
		chat.setModifiedDate(new Date());
		chatLocalService.updateChat(chat);
		
		return this.addMessage(message).getMessageId();
	}
}