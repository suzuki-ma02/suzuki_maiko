/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package jp.co.comture.chatbox.service;

/**
 * Provides the remote service utility for Message. This utility wraps
 * <code>jp.co.comture.chatbox.service.impl.MessageServiceImpl</code> and is an
 * access point for service operations in application layer code running on a
 * remote server. Methods of this service are expected to have security checks
 * based on the propagated JAAS credentials because this service can be
 * accessed remotely.
 *
 * @author Brian Wing Shun Chan
 * @see MessageService
 * @generated
 */
public class MessageServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>jp.co.comture.chatbox.service.impl.MessageServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static java.lang.String addMessage(
		java.lang.String chatId, java.lang.String openAiMessageId,
		boolean isBot, java.lang.String content, double token) {

		return getService().addMessage(
			chatId, openAiMessageId, isBot, content, token);
	}

	public static java.lang.String getMessages(java.lang.String chatId) {
		return getService().getMessages(chatId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static java.lang.String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	public static MessageService getService() {
		return _service;
	}

	public static void setService(MessageService service) {
		_service = service;
	}

	private static volatile MessageService _service;

}