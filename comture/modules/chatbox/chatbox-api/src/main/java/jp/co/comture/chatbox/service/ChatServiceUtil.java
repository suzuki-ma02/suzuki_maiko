/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package jp.co.comture.chatbox.service;

/**
 * Provides the remote service utility for Chat. This utility wraps
 * <code>jp.co.comture.chatbox.service.impl.ChatServiceImpl</code> and is an
 * access point for service operations in application layer code running on a
 * remote server. Methods of this service are expected to have security checks
 * based on the propagated JAAS credentials because this service can be
 * accessed remotely.
 *
 * @author Brian Wing Shun Chan
 * @see ChatService
 * @generated
 */
public class ChatServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>jp.co.comture.chatbox.service.impl.ChatServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static java.lang.String addChat(
		long userId, java.lang.String title) {

		return getService().addChat(userId, title);
	}

	public static boolean deleteChatAndMessages(java.lang.String chatId) {
		return getService().deleteChatAndMessages(chatId);
	}

	public static boolean editTitle(
		java.lang.String chatId, java.lang.String title) {

		return getService().editTitle(chatId, title);
	}

	public static java.lang.String getHistoryChats(long userId) {
		return getService().getHistoryChats(userId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static java.lang.String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	public static ChatService getService() {
		return _service;
	}

	public static void setService(ChatService service) {
		_service = service;
	}

	private static volatile ChatService _service;

}