/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package jp.co.comture.chatbox.configuration;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;
import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition.Scope;

import aQute.bnd.annotation.metatype.Meta;
import aQute.bnd.annotation.metatype.Meta.Type;

/**
 * @author Liferay
 */
@ExtendedObjectClassDefinition(category = "comture-chatbox", scope = Scope.SYSTEM)
@Meta.OCD(
	id = "jp.co.comture.chatbox.configuration.ChatBoxConfiguration",
	name = "chat-gpt-configuration"
)
public interface ChatBoxConfiguration {

	@Meta.AD(
		name = "chat-gpt-api-key",
		deflt = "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",
		type = Type.Password,
		required = true
	)
	public String chatGptApiKey();

	@Meta.AD(
		name = "chat-gpt-endo-point",
		deflt = "https://api.openai.com/v1/chat/completions",
		required = true
	)
	public String endPoint();

	@Meta.AD(
		name = "chat-gpt-model-name",
		deflt = "gpt-3.5-turbo",
		required = true
	)
	public String modelName();
	
	@Meta.AD(
			name = "chat-title",
			deflt = "ComGPT",
			required = true
	)
	public String chatTitle();
	
	@Meta.AD(
		name = "charactor-icon",
		deflt = "https://static.vecteezy.com/system/resources/thumbnails/004/996/790/small/robot-chatbot-icon-sign-free-vector.jpg",
		required = true
	)
	public String charactorIcon();
}