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

import org.osgi.service.component.annotations.Component;

import jp.co.comture.chatbot.service.base.MessageServiceBaseImpl;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = {
		"json.web.service.context.name=comture",
		"json.web.service.context.path=Message"
	},
	service = AopService.class
)
public class MessageServiceImpl extends MessageServiceBaseImpl {
	@Override
	public String addMessageNew(String chatId, String openAiMessageId, boolean isBot, String content, double token) {
		return messageLocalService.addMessageNew(chatId, openAiMessageId, isBot, content, token);
	}
	
	@Override
	public String getMessagesNew(String chatId) {
		return messageLocalService.getMessagesNew(chatId);
	}
}