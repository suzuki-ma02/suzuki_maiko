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

package jp.co.comture.chatbot.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.comture.chatbot.model.Chat;

/**
 * The persistence utility for the chat service. This utility wraps <code>jp.co.comture.chatbot.service.persistence.impl.ChatPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChatPersistence
 * @generated
 */
public class ChatUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
	 */
	public static void clearCache() {
		getPersistence().clearCache();
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static void clearCache(Chat chat) {
		getPersistence().clearCache(chat);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
	 */
	public static long countWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().countWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
	 */
	public static Map<Serializable, Chat> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<Chat> findWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<Chat> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<Chat> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<Chat> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static Chat update(Chat chat) {
		return getPersistence().update(chat);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static Chat update(Chat chat, ServiceContext serviceContext) {
		return getPersistence().update(chat, serviceContext);
	}

	/**
	 * Caches the chat in the entity cache if it is enabled.
	 *
	 * @param chat the chat
	 */
	public static void cacheResult(Chat chat) {
		getPersistence().cacheResult(chat);
	}

	/**
	 * Caches the chats in the entity cache if it is enabled.
	 *
	 * @param chats the chats
	 */
	public static void cacheResult(List<Chat> chats) {
		getPersistence().cacheResult(chats);
	}

	/**
	 * Creates a new chat with the primary key. Does not add the chat to the database.
	 *
	 * @param chatId the primary key for the new chat
	 * @return the new chat
	 */
	public static Chat create(String chatId) {
		return getPersistence().create(chatId);
	}

	/**
	 * Removes the chat with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat that was removed
	 * @throws NoSuchChatException if a chat with the primary key could not be found
	 */
	public static Chat remove(String chatId)
		throws jp.co.comture.chatbot.exception.NoSuchChatException {

		return getPersistence().remove(chatId);
	}

	public static Chat updateImpl(Chat chat) {
		return getPersistence().updateImpl(chat);
	}

	/**
	 * Returns the chat with the primary key or throws a <code>NoSuchChatException</code> if it could not be found.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat
	 * @throws NoSuchChatException if a chat with the primary key could not be found
	 */
	public static Chat findByPrimaryKey(String chatId)
		throws jp.co.comture.chatbot.exception.NoSuchChatException {

		return getPersistence().findByPrimaryKey(chatId);
	}

	/**
	 * Returns the chat with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat, or <code>null</code> if a chat with the primary key could not be found
	 */
	public static Chat fetchByPrimaryKey(String chatId) {
		return getPersistence().fetchByPrimaryKey(chatId);
	}

	/**
	 * Returns all the chats.
	 *
	 * @return the chats
	 */
	public static List<Chat> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the chats.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ChatModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of chats
	 * @param end the upper bound of the range of chats (not inclusive)
	 * @return the range of chats
	 */
	public static List<Chat> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the chats.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ChatModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of chats
	 * @param end the upper bound of the range of chats (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of chats
	 */
	public static List<Chat> findAll(
		int start, int end, OrderByComparator<Chat> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the chats.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ChatModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of chats
	 * @param end the upper bound of the range of chats (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of chats
	 */
	public static List<Chat> findAll(
		int start, int end, OrderByComparator<Chat> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the chats from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of chats.
	 *
	 * @return the number of chats
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static ChatPersistence getPersistence() {
		return _persistence;
	}

	private static volatile ChatPersistence _persistence;

}