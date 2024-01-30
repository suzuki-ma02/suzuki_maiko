/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package jp.co.comture.chatbox.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link ChatLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ChatLocalService
 * @generated
 */
public class ChatLocalServiceWrapper
	implements ChatLocalService, ServiceWrapper<ChatLocalService> {

	public ChatLocalServiceWrapper() {
		this(null);
	}

	public ChatLocalServiceWrapper(ChatLocalService chatLocalService) {
		_chatLocalService = chatLocalService;
	}

	/**
	 * Adds the chat to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ChatLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param chat the chat
	 * @return the chat that was added
	 */
	@Override
	public jp.co.comture.chatbox.model.Chat addChat(
		jp.co.comture.chatbox.model.Chat chat) {

		return _chatLocalService.addChat(chat);
	}

	@Override
	public String addChat(long userId, String title) {
		return _chatLocalService.addChat(userId, title);
	}

	/**
	 * Creates a new chat with the primary key. Does not add the chat to the database.
	 *
	 * @param chatId the primary key for the new chat
	 * @return the new chat
	 */
	@Override
	public jp.co.comture.chatbox.model.Chat createChat(String chatId) {
		return _chatLocalService.createChat(chatId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the chat from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ChatLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param chat the chat
	 * @return the chat that was removed
	 */
	@Override
	public jp.co.comture.chatbox.model.Chat deleteChat(
		jp.co.comture.chatbox.model.Chat chat) {

		return _chatLocalService.deleteChat(chat);
	}

	/**
	 * Deletes the chat with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ChatLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat that was removed
	 * @throws PortalException if a chat with the primary key could not be found
	 */
	@Override
	public jp.co.comture.chatbox.model.Chat deleteChat(String chatId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatLocalService.deleteChat(chatId);
	}

	@Override
	public boolean deleteChatAndMessages(String chatId) {
		return _chatLocalService.deleteChatAndMessages(chatId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _chatLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _chatLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _chatLocalService.dynamicQuery();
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

		return _chatLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>jp.co.comture.chatbox.model.impl.ChatModelImpl</code>.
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

		return _chatLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>jp.co.comture.chatbox.model.impl.ChatModelImpl</code>.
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

		return _chatLocalService.dynamicQuery(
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

		return _chatLocalService.dynamicQueryCount(dynamicQuery);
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

		return _chatLocalService.dynamicQueryCount(dynamicQuery, projection);
	}

	@Override
	public boolean editTitle(String chatId, String title) {
		return _chatLocalService.editTitle(chatId, title);
	}

	@Override
	public jp.co.comture.chatbox.model.Chat fetchChat(String chatId) {
		return _chatLocalService.fetchChat(chatId);
	}

	/**
	 * Returns the chat with the primary key.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat
	 * @throws PortalException if a chat with the primary key could not be found
	 */
	@Override
	public jp.co.comture.chatbox.model.Chat getChat(String chatId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatLocalService.getChat(chatId);
	}

	/**
	 * Returns a range of all the chats.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>jp.co.comture.chatbox.model.impl.ChatModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of chats
	 * @param end the upper bound of the range of chats (not inclusive)
	 * @return the range of chats
	 */
	@Override
	public java.util.List<jp.co.comture.chatbox.model.Chat> getChats(
		int start, int end) {

		return _chatLocalService.getChats(start, end);
	}

	/**
	 * Returns the number of chats.
	 *
	 * @return the number of chats
	 */
	@Override
	public int getChatsCount() {
		return _chatLocalService.getChatsCount();
	}

	@Override
	public String getHistoryChats(long userId) {
		return _chatLocalService.getHistoryChats(userId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _chatLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _chatLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the chat in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ChatLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param chat the chat
	 * @return the chat that was updated
	 */
	@Override
	public jp.co.comture.chatbox.model.Chat updateChat(
		jp.co.comture.chatbox.model.Chat chat) {

		return _chatLocalService.updateChat(chat);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _chatLocalService.getBasePersistence();
	}

	@Override
	public ChatLocalService getWrappedService() {
		return _chatLocalService;
	}

	@Override
	public void setWrappedService(ChatLocalService chatLocalService) {
		_chatLocalService = chatLocalService;
	}

	private ChatLocalService _chatLocalService;

}