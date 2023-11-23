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

import jp.co.comture.chatbox.exception.NoSuchChatBoxException;
import jp.co.comture.chatbox.model.ChatBox;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the chat box service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChatBoxUtil
 * @generated
 */
@ProviderType
public interface ChatBoxPersistence extends BasePersistence<ChatBox> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link ChatBoxUtil} to access the chat box persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Caches the chat box in the entity cache if it is enabled.
	 *
	 * @param chatBox the chat box
	 */
	public void cacheResult(ChatBox chatBox);

	/**
	 * Caches the chat boxes in the entity cache if it is enabled.
	 *
	 * @param chatBoxes the chat boxes
	 */
	public void cacheResult(java.util.List<ChatBox> chatBoxes);

	/**
	 * Creates a new chat box with the primary key. Does not add the chat box to the database.
	 *
	 * @param id the primary key for the new chat box
	 * @return the new chat box
	 */
	public ChatBox create(long id);

	/**
	 * Removes the chat box with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param id the primary key of the chat box
	 * @return the chat box that was removed
	 * @throws NoSuchChatBoxException if a chat box with the primary key could not be found
	 */
	public ChatBox remove(long id) throws NoSuchChatBoxException;

	public ChatBox updateImpl(ChatBox chatBox);

	/**
	 * Returns the chat box with the primary key or throws a <code>NoSuchChatBoxException</code> if it could not be found.
	 *
	 * @param id the primary key of the chat box
	 * @return the chat box
	 * @throws NoSuchChatBoxException if a chat box with the primary key could not be found
	 */
	public ChatBox findByPrimaryKey(long id) throws NoSuchChatBoxException;

	/**
	 * Returns the chat box with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param id the primary key of the chat box
	 * @return the chat box, or <code>null</code> if a chat box with the primary key could not be found
	 */
	public ChatBox fetchByPrimaryKey(long id);

	/**
	 * Returns all the chat boxes.
	 *
	 * @return the chat boxes
	 */
	public java.util.List<ChatBox> findAll();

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
	public java.util.List<ChatBox> findAll(int start, int end);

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
	public java.util.List<ChatBox> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<ChatBox>
			orderByComparator);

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
	public java.util.List<ChatBox> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<ChatBox>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the chat boxes from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of chat boxes.
	 *
	 * @return the number of chat boxes
	 */
	public int countAll();

}