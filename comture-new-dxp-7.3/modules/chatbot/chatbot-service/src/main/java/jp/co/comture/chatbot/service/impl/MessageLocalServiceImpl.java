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

package jp.co.comture.chatbot.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import jp.co.comture.chatbot.constants.Constants;
import jp.co.comture.chatbot.model.Chat;
import jp.co.comture.chatbot.model.Message;
import jp.co.comture.chatbot.model.customize.ReturnMessage;
import jp.co.comture.chatbot.service.ChatLocalService;
import jp.co.comture.chatbot.service.base.MessageLocalServiceBaseImpl;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=jp.co.comture.chatbot.model.Message",
	service = AopService.class
)
public class MessageLocalServiceImpl extends MessageLocalServiceBaseImpl {
	@Reference
	protected ChatLocalService chatLocalService;
	
	@Override
	public String addMessageNew(String chatId, String openAiMessageId, boolean isBot, String content, double token) {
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
	
	@Override
	public String getMessagesNew(String chatId) {
		
		DynamicQuery dynamicQuery = this.dynamicQuery();
		dynamicQuery.add(PropertyFactoryUtil.forName(Constants.COLUMN_CHAT_ID).eq(chatId));
		List<Message> messageList = dynamicQuery(dynamicQuery, -1, -1);
		List<ReturnMessage> returnMessageList = 
			messageList.stream()
					.sorted((o1,o2)->o1.getCreateDate().compareTo(o2.getCreateDate()))
					.map(message->{
						ReturnMessage returnMessage = new ReturnMessage();
						returnMessage.setContent(message.getContent());
						returnMessage.setIsBot(message.getIsBot());
		
						return returnMessage;
		}).collect(Collectors.toList());
	
		ObjectMapper mapper = new ObjectMapper();
		String resultStr = "";
		try {
			resultStr = mapper.writeValueAsString(returnMessageList);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		
		return resultStr;
	}
}