/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package jp.co.comture.chatbox.service;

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
	public String addChat(long userId, String title) {
		return _chatService.addChat(userId, title);
	}

	@Override
	public boolean deleteChatAndMessages(String chatId) {
		return _chatService.deleteChatAndMessages(chatId);
	}

	@Override
	public boolean editTitle(String chatId, String title) {
		return _chatService.editTitle(chatId, title);
	}

	@Override
	public String getHistoryChats(long userId) {
		return _chatService.getHistoryChats(userId);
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
	public ChatService getWrappedService() {
		return _chatService;
	}

	@Override
	public void setWrappedService(ChatService chatService) {
		_chatService = chatService;
	}

	private ChatService _chatService;

}