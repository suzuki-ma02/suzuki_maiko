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

import jp.co.comture.chatbox.service.base.ChatBoxServiceBaseImpl;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = {
		"json.web.service.context.name=comture",
		"json.web.service.context.path=ChatBox"
	},
	service = AopService.class
)
public class ChatBoxServiceImpl extends ChatBoxServiceBaseImpl {
	
//	String OPENAI_SECRET_KEY = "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";
//	String MODEL_NAME = "gpt-3.5-turbo";
//	
//	
//	@Override
//	public String getChatAnswer(String ques) {
//		OpenAIClient client = new OpenAIClientBuilder()
//			    .credential(new KeyCredential(OPENAI_SECRET_KEY))
//			    .buildClient();
//		
//		
//		return "***";
//	}
}