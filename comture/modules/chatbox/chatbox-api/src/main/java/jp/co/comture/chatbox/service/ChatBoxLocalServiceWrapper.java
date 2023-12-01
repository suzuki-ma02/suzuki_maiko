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

package jp.co.comture.chatbox.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link ChatBoxLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ChatBoxLocalService
 * @generated
 */
public class ChatBoxLocalServiceWrapper
	implements ChatBoxLocalService, ServiceWrapper<ChatBoxLocalService> {

	public ChatBoxLocalServiceWrapper(ChatBoxLocalService chatBoxLocalService) {
		_chatBoxLocalService = chatBoxLocalService;
	}

	/**
	 * Adds the chat box to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ChatBoxLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param chatBox the chat box
	 * @return the chat box that was added
	 */
	@Override
	public jp.co.comture.chatbox.model.ChatBox addChatBox(
		jp.co.comture.chatbox.model.ChatBox chatBox) {

		return _chatBoxLocalService.addChatBox(chatBox);
	}

	@Override
	public String callChatGPTApi(String userInput) {
		return _chatBoxLocalService.callChatGPTApi(userInput);
	}

	/**
	 * Creates a new chat box with the primary key. Does not add the chat box to the database.
	 *
	 * @param id the primary key for the new chat box
	 * @return the new chat box
	 */
	@Override
	public jp.co.comture.chatbox.model.ChatBox createChatBox(long id) {
		return _chatBoxLocalService.createChatBox(id);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatBoxLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the chat box from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ChatBoxLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param chatBox the chat box
	 * @return the chat box that was removed
	 */
	@Override
	public jp.co.comture.chatbox.model.ChatBox deleteChatBox(
		jp.co.comture.chatbox.model.ChatBox chatBox) {

		return _chatBoxLocalService.deleteChatBox(chatBox);
	}

	/**
	 * Deletes the chat box with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ChatBoxLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param id the primary key of the chat box
	 * @return the chat box that was removed
	 * @throws PortalException if a chat box with the primary key could not be found
	 */
	@Override
	public jp.co.comture.chatbox.model.ChatBox deleteChatBox(long id)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatBoxLocalService.deleteChatBox(id);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatBoxLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _chatBoxLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _chatBoxLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>jp.co.comture.chatbox.model.impl.ChatBoxModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _chatBoxLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>jp.co.comture.chatbox.model.impl.ChatBoxModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _chatBoxLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _chatBoxLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _chatBoxLocalService.dynamicQueryCount(dynamicQuery, projection);
	}

	@Override
	public jp.co.comture.chatbox.model.ChatBox fetchChatBox(long id) {
		return _chatBoxLocalService.fetchChatBox(id);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _chatBoxLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the chat box with the primary key.
	 *
	 * @param id the primary key of the chat box
	 * @return the chat box
	 * @throws PortalException if a chat box with the primary key could not be found
	 */
	@Override
	public jp.co.comture.chatbox.model.ChatBox getChatBox(long id)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatBoxLocalService.getChatBox(id);
	}

	/**
	 * Returns a range of all the chat boxes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>jp.co.comture.chatbox.model.impl.ChatBoxModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of chat boxes
	 * @param end the upper bound of the range of chat boxes (not inclusive)
	 * @return the range of chat boxes
	 */
	@Override
	public java.util.List<jp.co.comture.chatbox.model.ChatBox> getChatBoxes(
		int start, int end) {

		return _chatBoxLocalService.getChatBoxes(start, end);
	}

	/**
	 * Returns the number of chat boxes.
	 *
	 * @return the number of chat boxes
	 */
	@Override
	public int getChatBoxesCount() {
		return _chatBoxLocalService.getChatBoxesCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _chatBoxLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _chatBoxLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatBoxLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the chat box in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ChatBoxLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param chatBox the chat box
	 * @return the chat box that was updated
	 */
	@Override
	public jp.co.comture.chatbox.model.ChatBox updateChatBox(
		jp.co.comture.chatbox.model.ChatBox chatBox) {

		return _chatBoxLocalService.updateChatBox(chatBox);
	}

	@Override
	public ChatBoxLocalService getWrappedService() {
		return _chatBoxLocalService;
	}

	@Override
	public void setWrappedService(ChatBoxLocalService chatBoxLocalService) {
		_chatBoxLocalService = chatBoxLocalService;
	}

	private ChatBoxLocalService _chatBoxLocalService;

}