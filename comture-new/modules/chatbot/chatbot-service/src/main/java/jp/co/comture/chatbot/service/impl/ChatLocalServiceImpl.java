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
import com.liferay.portal.kernel.exception.PortalException;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Component;

import jp.co.comture.chatbot.constants.Constants;
import jp.co.comture.chatbot.model.Chat;
import jp.co.comture.chatbot.model.Message;
import jp.co.comture.chatbot.model.customize.ReturnChat;
import jp.co.comture.chatbot.service.MessageLocalServiceUtil;
import jp.co.comture.chatbot.service.base.ChatLocalServiceBaseImpl;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=jp.co.comture.chatbot.model.Chat",
	service = AopService.class
)
public class ChatLocalServiceImpl extends ChatLocalServiceBaseImpl {
	@Override
	public String addChatNew(long userId, String title) {
		String chatId = UUID.randomUUID().toString();
		Chat chat = this.createChat(chatId);
		chat.setUserId(userId);

		int sortNumber = this.getMinSortNumber(userId) - 1;
		chat.setSortNumber(sortNumber);
		
		if(title.length() > 75) chat.setTitle(title.substring(0, 75));
		else chat.setTitle(title);
		
		chat.setCreateDate(new Date());
		
		return this.addChat(chat).getChatId();
	}
	
	@Override
	public String getHistoryChatsNew(long userId) {
		DynamicQuery dynamicQuery = this.dynamicQuery();
		dynamicQuery.add(PropertyFactoryUtil.forName(Constants.COLUMN_USER_ID).eq(userId));
		List<Chat> chatList = dynamicQuery(dynamicQuery, -1, -1, Constants.ORDER_BY_SORT_NUMBER_ASC);
		List<ReturnChat> returnChatList = 
			chatList.stream()
					.map(chat->{
						ReturnChat returnChat = new ReturnChat();
						returnChat.setChatId(chat.getChatId());
						returnChat.setTitle(chat.getTitle());
						returnChat.setSortNumber(chat.getSortNumber());
						returnChat.setModifiedDate(chat.getModifiedDate());
		
						return returnChat;
		}).collect(Collectors.toList());
	
		ObjectMapper mapper = new ObjectMapper();
		String resultStr = "";
		try {
			resultStr = mapper.writeValueAsString(returnChatList);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		
		return resultStr;
	}
	
	@Override
	public boolean deleteChatAndMessagesNew(String chatId) {
		DynamicQuery dynamicQuery = MessageLocalServiceUtil.dynamicQuery();
		dynamicQuery.add(PropertyFactoryUtil.forName(Constants.COLUMN_CHAT_ID).eq(chatId));
		List<Message> messageList = dynamicQuery(dynamicQuery, -1, -1);
		
		try {
			messageList.forEach(message->MessageLocalServiceUtil.deleteMessage(message));
			this.deleteChat(chatId);
			return true;
		} catch (PortalException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return false;
	}
	
	@Override
	public boolean editTitleNew(String chatId, String title) {
		Chat chat = this.fetchChat(chatId);
		chat.setModifiedDate(new Date());
		
		if(title.length() > 75) chat.setTitle(title.substring(0, 75));
		else chat.setTitle(title);
		
		this.updateChat(chat);
		return true;
	}
	
	@Override
	public boolean updateSortNumberNew(List<String> sortChatIdList, long userId) {
		int count = sortChatIdList.size();
		
		for(int i=0; i<count; i++) {
			Chat chat = this.fetchChat(sortChatIdList.get(i));
			chat.setSortNumber(i);
			chat.setModifiedDate(new Date());
			this.updateChat(chat);
		}
		
		return true;
	}
	
	private int getMinSortNumber(long userId) {
		DynamicQuery dynamicQuery = this.dynamicQuery();
		dynamicQuery.add(PropertyFactoryUtil.forName(Constants.COLUMN_USER_ID).eq(userId));
		List<Chat> chatList = dynamicQuery(dynamicQuery, -1, -1);
		
		return chatList.stream().map(Chat::getSortNumber).min((o1, o2)->o1.compareTo(o2)).orElse(0);
	}
}