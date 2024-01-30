/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package jp.co.comture.chatbox.service.http;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.HttpPrincipal;
import com.liferay.portal.kernel.service.http.TunnelUtil;
import com.liferay.portal.kernel.util.MethodHandler;
import com.liferay.portal.kernel.util.MethodKey;

import jp.co.comture.chatbox.service.ChatServiceUtil;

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
 * @generated
 */
public class ChatServiceHttp {

	public static String addChat(
		HttpPrincipal httpPrincipal, long userId, String title) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "addChat", _addChatParameterTypes0);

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

	public static String getHistoryChats(
		HttpPrincipal httpPrincipal, long userId) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "getHistoryChats",
				_getHistoryChatsParameterTypes1);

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

	public static boolean deleteChatAndMessages(
		HttpPrincipal httpPrincipal, String chatId) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "deleteChatAndMessages",
				_deleteChatAndMessagesParameterTypes2);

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

	public static boolean editTitle(
		HttpPrincipal httpPrincipal, String chatId, String title) {

		try {
			MethodKey methodKey = new MethodKey(
				ChatServiceUtil.class, "editTitle", _editTitleParameterTypes3);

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

	private static Log _log = LogFactoryUtil.getLog(ChatServiceHttp.class);

	private static final Class<?>[] _addChatParameterTypes0 = new Class[] {
		long.class, String.class
	};
	private static final Class<?>[] _getHistoryChatsParameterTypes1 =
		new Class[] {long.class};
	private static final Class<?>[] _deleteChatAndMessagesParameterTypes2 =
		new Class[] {String.class};
	private static final Class<?>[] _editTitleParameterTypes3 = new Class[] {
		String.class, String.class
	};

}