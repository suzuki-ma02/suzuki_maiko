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

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import jp.co.comture.chatbox.exception.NoSuchChatException;
import jp.co.comture.chatbox.model.Chat;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the chat service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChatUtil
 * @generated
 */
@ProviderType
public interface ChatPersistence extends BasePersistence<Chat> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link ChatUtil} to access the chat persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Caches the chat in the entity cache if it is enabled.
	 *
	 * @param chat the chat
	 */
	public void cacheResult(Chat chat);

	/**
	 * Caches the chats in the entity cache if it is enabled.
	 *
	 * @param chats the chats
	 */
	public void cacheResult(java.util.List<Chat> chats);

	/**
	 * Creates a new chat with the primary key. Does not add the chat to the database.
	 *
	 * @param chatId the primary key for the new chat
	 * @return the new chat
	 */
	public Chat create(String chatId);

	/**
	 * Removes the chat with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat that was removed
	 * @throws NoSuchChatException if a chat with the primary key could not be found
	 */
	public Chat remove(String chatId) throws NoSuchChatException;

	public Chat updateImpl(Chat chat);

	/**
	 * Returns the chat with the primary key or throws a <code>NoSuchChatException</code> if it could not be found.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat
	 * @throws NoSuchChatException if a chat with the primary key could not be found
	 */
	public Chat findByPrimaryKey(String chatId) throws NoSuchChatException;

	/**
	 * Returns the chat with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat, or <code>null</code> if a chat with the primary key could not be found
	 */
	public Chat fetchByPrimaryKey(String chatId);

	/**
	 * Returns all the chats.
	 *
	 * @return the chats
	 */
	public java.util.List<Chat> findAll();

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
	public java.util.List<Chat> findAll(int start, int end);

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
	public java.util.List<Chat> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Chat>
			orderByComparator);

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
	public java.util.List<Chat> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Chat>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the chats from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of chats.
	 *
	 * @return the number of chats
	 */
	public int countAll();

}