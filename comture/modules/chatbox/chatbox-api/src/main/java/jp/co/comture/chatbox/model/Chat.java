/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package jp.co.comture.chatbox.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The extended model interface for the Chat service. Represents a row in the &quot;ai_chat&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see ChatModel
 * @generated
 */
@ImplementationClassName("jp.co.comture.chatbox.model.impl.ChatImpl")
@ProviderType
public interface Chat extends ChatModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>jp.co.comture.chatbox.model.impl.ChatImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<Chat, String> CHAT_ID_ACCESSOR =
		new Accessor<Chat, String>() {

			@Override
			public String get(Chat chat) {
				return chat.getChatId();
			}

			@Override
			public Class<String> getAttributeClass() {
				return String.class;
			}

			@Override
			public Class<Chat> getTypeClass() {
				return Chat.class;
			}

		};

}