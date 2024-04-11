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

package jp.co.comture.chatbot.service.http;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.HttpPrincipal;
import com.liferay.portal.kernel.service.http.TunnelUtil;
import com.liferay.portal.kernel.util.MethodHandler;
import com.liferay.portal.kernel.util.MethodKey;

import jp.co.comture.chatbot.service.ChatServiceUtil;

/**
 * Provides the HTTP utility for the
 * <code>ChatServiceUtil</code> service
 * utility. The
 * static methods of this class calls the same methods of the service utility.
 * However, the signatures are different because it requires an additional
 * <code>HttpPrincipal</code> parameter.
 *
 * <p>
 * The benefits of using the HTTP utility is that it is fast and allows for
 * tunneling without the cost of serializing to text. The drawback is that it
 * only works with Java.
 * </p>
 *
 * <p>
 * Set the property <b>tunnel.servlet.hosts.allowed</b> in portal.properties to
 * configure security.
 * </p>
 *
 * <p>
 * The HTTP utility is only generated for remote services.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChatServiceSoap
 * @generated
 */
public class ChatServiceHttp {

	public static String addChatNew(
		HttpPrincipal httpPrincipal, long userId, String title) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "addChatNew",
				_addChatNewParameterTypes0);

			MethodHandler methodHandler = new MethodHandler(
				methodKey, userId, title);

			Object returnObj = null;

			try {
				returnObj = TunnelUtil.invoke(httpPrincipal, methodHandler);
			}
			catch (Exception exception) {
				throw new com.liferay.portal.kernel.exception.SystemException(
					exception);
			}

			return (String)returnObj;
		}
		catch (com.liferay.portal.kernel.exception.SystemException
					systemException) {

			_log.error(systemException, systemException);

			throw systemException;
		}
	}

	public static String getHistoryChatsNew(
		HttpPrincipal httpPrincipal, long userId) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "getHistoryChatsNew",
				_getHistoryChatsNewParameterTypes1);

			MethodHandler methodHandler = new MethodHandler(methodKey, userId);

			Object returnObj = null;

			try {
				returnObj = TunnelUtil.invoke(httpPrincipal, methodHandler);
			}
			catch (Exception exception) {
				throw new com.liferay.portal.kernel.exception.SystemException(
					exception);
			}

			return (String)returnObj;
		}
		catch (com.liferay.portal.kernel.exception.SystemException
					systemException) {

			_log.error(systemException, systemException);

			throw systemException;
		}
	}

	public static boolean deleteChatAndMessagesNew(
		HttpPrincipal httpPrincipal, String chatId) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "deleteChatAndMessagesNew",
				_deleteChatAndMessagesNewParameterTypes2);

			MethodHandler methodHandler = new MethodHandler(methodKey, chatId);

			Object returnObj = null;

			try {
				returnObj = TunnelUtil.invoke(httpPrincipal, methodHandler);
			}
			catch (Exception exception) {
				throw new com.liferay.portal.kernel.exception.SystemException(
					exception);
			}

			return ((Boolean)returnObj).booleanValue();
		}
		catch (com.liferay.portal.kernel.exception.SystemException
					systemException) {

			_log.error(systemException, systemException);

			throw systemException;
		}
	}

	public static boolean editTitleNew(
		HttpPrincipal httpPrincipal, String chatId, String title) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "editTitleNew",
				_editTitleNewParameterTypes3);

			MethodHandler methodHandler = new MethodHandler(
				methodKey, chatId, title);

			Object returnObj = null;

			try {
				returnObj = TunnelUtil.invoke(httpPrincipal, methodHandler);
			}
			catch (Exception exception) {
				throw new com.liferay.portal.kernel.exception.SystemException(
					exception);
			}

			return ((Boolean)returnObj).booleanValue();
		}
		catch (com.liferay.portal.kernel.exception.SystemException
					systemException) {

			_log.error(systemException, systemException);

			throw systemException;
		}
	}

	public static boolean updateSortNumberNew(
		HttpPrincipal httpPrincipal, java.util.List<String> sortChatIdList,
		com.liferay.portal.kernel.service.ServiceContext serviceContext) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "updateSortNumberNew",
				_updateSortNumberNewParameterTypes4);

			MethodHandler methodHandler = new MethodHandler(
				methodKey, sortChatIdList, serviceContext);

			Object returnObj = null;

			try {
				returnObj = TunnelUtil.invoke(httpPrincipal, methodHandler);
			}
			catch (Exception exception) {
				throw new com.liferay.portal.kernel.exception.SystemException(
					exception);
			}

			return ((Boolean)returnObj).booleanValue();
		}
		catch (com.liferay.portal.kernel.exception.SystemException
					systemException) {

			_log.error(systemException, systemException);

			throw systemException;
		}
	}

	private static Log _log = LogFactoryUtil.getLog(ChatServiceHttp.class);

	private static final Class<?>[] _addChatNewParameterTypes0 = new Class[] {
		long.class, String.class
	};
	private static final Class<?>[] _getHistoryChatsNewParameterTypes1 =
		new Class[] {long.class};
	private static final Class<?>[] _deleteChatAndMessagesNewParameterTypes2 =
		new Class[] {String.class};
	private static final Class<?>[] _editTitleNewParameterTypes3 = new Class[] {
		String.class, String.class
	};
	private static final Class<?>[] _updateSortNumberNewParameterTypes4 =
		new Class[] {
			java.util.List.class,
			com.liferay.portal.kernel.service.ServiceContext.class
		};

}