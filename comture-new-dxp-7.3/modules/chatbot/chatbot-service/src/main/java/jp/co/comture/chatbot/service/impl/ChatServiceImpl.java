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

import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.service.ServiceContext;

import java.util.List;

import org.osgi.service.component.annotations.Component;

import jp.co.comture.chatbot.service.base.ChatServiceBaseImpl;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = {
		"json.web.service.context.name=comture",
		"json.web.service.context.path=Chat"
	},
	service = AopService.class
)
public class ChatServiceImpl extends ChatServiceBaseImpl {
	@Override
	public String addChat(long userId, String title) {
		return chatLocalService.addChat(userId, title);
	}
	
	@Override
	public String getHistoryChats(long userId) {
		return chatLocalService.getHistoryChats(userId);
	}
	
	@Override
	public boolean deleteChatAndMessages(String chatId) {
		return chatLocalService.deleteChatAndMessages(chatId);
	}
	
	@Override
	public boolean editTitle(String chatId, String title) {
		return chatLocalService.editTitle(chatId, title);
	}
	
	@Override
	public boolean updateSortNumber(List<String> sortChatIdList, ServiceContext serviceContext) {
		return chatLocalService.updateSortNumber(sortChatIdList, serviceContext.getUserId());
	}
}