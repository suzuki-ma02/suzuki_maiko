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

import java.io.IOException;
import java.util.Arrays;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import jp.co.comture.chatbox.service.base.ChatBoxLocalServiceBaseImpl;
import jp.co.comture.chatbox.service.configuration.ChatBoxConfigurationHelper;
import jp.co.comture.chatbox.service.configuration.ChatGPTRequest;
import jp.co.comture.chatbox.service.configuration.ChatGPTRequest.Message;
import jp.co.comture.chatbox.service.configuration.ChatGPTResponse;
import jp.co.comture.chatbox.service.configuration.ChatGptConstant;
import jp.co.comture.chatbox.service.configuration.ChatGptUtil;


/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=jp.co.comture.chatbox.model.ChatBox",
	service = AopService.class
)
public class ChatBoxLocalServiceImpl extends ChatBoxLocalServiceBaseImpl {

	@Reference
	private ChatBoxConfigurationHelper configHelper;

	@Override
	public String callChatGPTApi(String userInput) {
		
		Message message1 = new Message();
		message1.setRole(ChatGptConstant.ROLE_SYSTEM);
		message1.setContent(ChatGptConstant.ROLE_SYSTEM_CONTENT);
		
		Message message2 = new Message();
		message2.setRole(ChatGptConstant.ROLE_ASSISTANT);
		message2.setContent(ChatGptConstant.ROLE_ASSISTANT_CONTENT);
		
		Message message3 = new Message();
		message3.setContent(userInput);
		
		ChatGPTRequest gptRequest = new ChatGPTRequest();
		gptRequest.setModel(configHelper.getModelName());
		gptRequest.setMessages(Arrays.asList(message1, message2, message3));
		ChatGPTResponse chatGPTResponse = null;
		
		try {
			chatGPTResponse = ChatGptUtil.callChatGPTApi(gptRequest, configHelper.getChatGptApiKey(), configHelper.getEndPoint());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(chatGPTResponse.toString());
		//System.out.println(chatGPTResponse.getChoices().get(0).getContent());
		
		return chatGPTResponse.getChoices().get(0).getMessage().getContent();
	}
}