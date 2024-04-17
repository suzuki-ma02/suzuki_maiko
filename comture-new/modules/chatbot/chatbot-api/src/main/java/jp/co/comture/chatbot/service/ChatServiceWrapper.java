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

package jp.co.comture.chatbot.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link ChatService}.
 *
 * @author Brian Wing Shun Chan
 * @see ChatService
 * @generated
 */
public class ChatServiceWrapper
	implements ChatService, ServiceWrapper<ChatService> {

	public ChatServiceWrapper() {
		this(null);
	}

	public ChatServiceWrapper(ChatService chatService) {
		_chatService = chatService;
	}

	@Override
	public String addChatNew(long userId, String title) {
		return _chatService.addChatNew(userId, title);
	}

	@Override
	public boolean deleteChatAndMessagesNew(String chatId) {
		return _chatService.deleteChatAndMessagesNew(chatId);
	}

	@Override
	public boolean editTitleNew(String chatId, String title) {
		return _chatService.editTitleNew(chatId, title);
	}

	@Override
	public String getHistoryChatsNew(long userId) {
		return _chatService.getHistoryChatsNew(userId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _chatService.getOSGiServiceIdentifier();
	}

	@Override
	public boolean updateSortNumberNew(
		java.util.List<String> sortChatIdList,
		com.liferay.portal.kernel.service.ServiceContext serviceContext) {

		return _chatService.updateSortNumberNew(sortChatIdList, serviceContext);
	}

	@Override
	public ChatService getWrappedService() {
		return _chatService;
	}

	@Override
	public void setWrappedService(ChatService chatService) {
		_chatService = chatService;
	}

	private ChatService _chatService;

}