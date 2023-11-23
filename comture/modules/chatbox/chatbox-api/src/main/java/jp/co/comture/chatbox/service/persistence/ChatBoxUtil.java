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

package jp.co.comture.chatbox.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.comture.chatbox.model.ChatBox;

/**
 * The persistence utility for the chat box service. This utility wraps <code>jp.co.comture.chatbox.service.persistence.impl.ChatBoxPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChatBoxPersistence
 * @generated
 */
public class ChatBoxUtil {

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
	public static void clearCache(ChatBox chatBox) {
		getPersistence().clearCache(chatBox);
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
	public static Map<Serializable, ChatBox> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<ChatBox> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<ChatBox> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<ChatBox> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<ChatBox> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static ChatBox update(ChatBox chatBox) {
		return getPersistence().update(chatBox);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static ChatBox update(
		ChatBox chatBox, ServiceContext serviceContext) {

		return getPersistence().update(chatBox, serviceContext);
	}

	/**
	 * Caches the chat box in the entity cache if it is enabled.
	 *
	 * @param chatBox the chat box
	 */
	public static void cacheResult(ChatBox chatBox) {
		getPersistence().cacheResult(chatBox);
	}

	/**
	 * Caches the chat boxes in the entity cache if it is enabled.
	 *
	 * @param chatBoxes the chat boxes
	 */
	public static void cacheResult(List<ChatBox> chatBoxes) {
		getPersistence().cacheResult(chatBoxes);
	}

	/**
	 * Creates a new chat box with the primary key. Does not add the chat box to the database.
	 *
	 * @param id the primary key for the new chat box
	 * @return the new chat box
	 */
	public static ChatBox create(long id) {
		return getPersistence().create(id);
	}

	/**
	 * Removes the chat box with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param id the primary key of the chat box
	 * @return the chat box that was removed
	 * @throws NoSuchChatBoxException if a chat box with the primary key could not be found
	 */
	public static ChatBox remove(long id)
		throws jp.co.comture.chatbox.exception.NoSuchChatBoxException {

		return getPersistence().remove(id);
	}

	public static ChatBox updateImpl(ChatBox chatBox) {
		return getPersistence().updateImpl(chatBox);
	}

	/**
	 * Returns the chat box with the primary key or throws a <code>NoSuchChatBoxException</code> if it could not be found.
	 *
	 * @param id the primary key of the chat box
	 * @return the chat box
	 * @throws NoSuchChatBoxException if a chat box with the primary key could not be found
	 */
	public static ChatBox findByPrimaryKey(long id)
		throws jp.co.comture.chatbox.exception.NoSuchChatBoxException {

		return getPersistence().findByPrimaryKey(id);
	}

	/**
	 * Returns the chat box with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param id the primary key of the chat box
	 * @return the chat box, or <code>null</code> if a chat box with the primary key could not be found
	 */
	public static ChatBox fetchByPrimaryKey(long id) {
		return getPersistence().fetchByPrimaryKey(id);
	}

	/**
	 * Returns all the chat boxes.
	 *
	 * @return the chat boxes
	 */
	public static List<ChatBox> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the chat boxes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ChatBoxModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of chat boxes
	 * @param end the upper bound of the range of chat boxes (not inclusive)
	 * @return the range of chat boxes
	 */
	public static List<ChatBox> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the chat boxes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ChatBoxModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of chat boxes
	 * @param end the upper bound of the range of chat boxes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of chat boxes
	 */
	public static List<ChatBox> findAll(
		int start, int end, OrderByComparator<ChatBox> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the chat boxes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ChatBoxModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of chat boxes
	 * @param end the upper bound of the range of chat boxes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of chat boxes
	 */
	public static List<ChatBox> findAll(
		int start, int end, OrderByComparator<ChatBox> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the chat boxes from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of chat boxes.
	 *
	 * @return the number of chat boxes
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static ChatBoxPersistence getPersistence() {
		return _persistence;
	}

	private static volatile ChatBoxPersistence _persistence;

}