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

package jp.co.comture.chatbot.service;

import java.util.List;

/**
 * Provides the remote service utility for Chat. This utility wraps
 * <code>jp.co.comture.chatbot.service.impl.ChatServiceImpl</code> and is an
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
	 * Never modify this class directly. Add custom service methods to <code>jp.co.comture.chatbot.service.impl.ChatServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static String addChatNew(long userId, String title) {
		return getService().addChatNew(userId, title);
	}

	public static boolean deleteChatAndMessagesNew(String chatId) {
		return getService().deleteChatAndMessagesNew(chatId);
	}

	public static boolean editTitleNew(String chatId, String title) {
		return getService().editTitleNew(chatId, title);
	}

	public static String getHistoryChatsNew(long userId) {
		return getService().getHistoryChatsNew(userId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	public static boolean updateSortNumberNew(
		List<String> sortChatIdList,
		com.liferay.portal.kernel.service.ServiceContext serviceContext) {

		return getService().updateSortNumberNew(sortChatIdList, serviceContext);
	}

	public static ChatService getService() {
		return _service;
	}

	private static volatile ChatService _service;

}