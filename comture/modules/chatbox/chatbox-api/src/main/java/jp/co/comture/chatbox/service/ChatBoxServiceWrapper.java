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

package jp.co.comture.chatbox.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link ChatBoxService}.
 *
 * @author Brian Wing Shun Chan
 * @see ChatBoxService
 * @generated
 */
public class ChatBoxServiceWrapper
	implements ChatBoxService, ServiceWrapper<ChatBoxService> {

	public ChatBoxServiceWrapper(ChatBoxService chatBoxService) {
		_chatBoxService = chatBoxService;
	}

	@Override
	public String callChatGPTApi(String userInput) {
		return _chatBoxService.callChatGPTApi(userInput);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _chatBoxService.getOSGiServiceIdentifier();
	}

	@Override
	public ChatBoxService getWrappedService() {
		return _chatBoxService;
	}

	@Override
	public void setWrappedService(ChatBoxService chatBoxService) {
		_chatBoxService = chatBoxService;
	}

	private ChatBoxService _chatBoxService;

}