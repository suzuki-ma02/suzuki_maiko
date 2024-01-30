/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package jp.co.comture.chatbox.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link MessageService}.
 *
 * @author Brian Wing Shun Chan
 * @see MessageService
 * @generated
 */
public class MessageServiceWrapper
	implements MessageService, ServiceWrapper<MessageService> {

	public MessageServiceWrapper() {
		this(null);
	}

	public MessageServiceWrapper(MessageService messageService) {
		_messageService = messageService;
	}

	@Override
	public String addMessage(
		String chatId, String openAiMessageId, boolean isBot, String content,
		double token) {

		return _messageService.addMessage(
			chatId, openAiMessageId, isBot, content, token);
	}

	@Override
	public String getMessages(String chatId) {
		return _messageService.getMessages(chatId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _messageService.getOSGiServiceIdentifier();
	}

	@Override
	public MessageService getWrappedService() {
		return _messageService;
	}

	@Override
	public void setWrappedService(MessageService messageService) {
		_messageService = messageService;
	}

	private MessageService _messageService;

}