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

package jp.co.comture.chatbox.service.persistence.impl;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.MapUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.ProxyUtil;

import java.io.Serializable;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import jp.co.comture.chatbox.exception.NoSuchChatException;
import jp.co.comture.chatbox.model.Chat;
import jp.co.comture.chatbox.model.impl.ChatImpl;
import jp.co.comture.chatbox.model.impl.ChatModelImpl;
import jp.co.comture.chatbox.service.persistence.ChatPersistence;
import jp.co.comture.chatbox.service.persistence.ChatUtil;
import jp.co.comture.chatbox.service.persistence.impl.constants.ComturePersistenceConstants;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the chat service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = ChatPersistence.class)
public class ChatPersistenceImpl
	extends BasePersistenceImpl<Chat> implements ChatPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>ChatUtil</code> to access the chat persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		ChatImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;

	public ChatPersistenceImpl() {
		setModelClass(Chat.class);

		setModelImplClass(ChatImpl.class);
		setModelPKClass(String.class);
	}

	/**
	 * Caches the chat in the entity cache if it is enabled.
	 *
	 * @param chat the chat
	 */
	@Override
	public void cacheResult(Chat chat) {
		dummyEntityCache.putResult(ChatImpl.class, chat.getPrimaryKey(), chat);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the chats in the entity cache if it is enabled.
	 *
	 * @param chats the chats
	 */
	@Override
	public void cacheResult(List<Chat> chats) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (chats.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (Chat chat : chats) {
			if (dummyEntityCache.getResult(
					ChatImpl.class, chat.getPrimaryKey()) == null) {

				cacheResult(chat);
			}
		}
	}

	/**
	 * Clears the cache for all chats.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>com.liferay.portal.kernel.dao.orm.FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		dummyEntityCache.clearCache(ChatImpl.class);

		dummyFinderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the chat.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>com.liferay.portal.kernel.dao.orm.FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(Chat chat) {
		dummyEntityCache.removeResult(ChatImpl.class, chat);
	}

	@Override
	public void clearCache(List<Chat> chats) {
		for (Chat chat : chats) {
			dummyEntityCache.removeResult(ChatImpl.class, chat);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			dummyEntityCache.removeResult(ChatImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new chat with the primary key. Does not add the chat to the database.
	 *
	 * @param chatId the primary key for the new chat
	 * @return the new chat
	 */
	@Override
	public Chat create(String chatId) {
		Chat chat = new ChatImpl();

		chat.setNew(true);
		chat.setPrimaryKey(chatId);

		return chat;
	}

	/**
	 * Removes the chat with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat that was removed
	 * @throws NoSuchChatException if a chat with the primary key could not be found
	 */
	@Override
	public Chat remove(String chatId) throws NoSuchChatException {
		return remove((Serializable)chatId);
	}

	/**
	 * Removes the chat with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the chat
	 * @return the chat that was removed
	 * @throws NoSuchChatException if a chat with the primary key could not be found
	 */
	@Override
	public Chat remove(Serializable primaryKey) throws NoSuchChatException {
		Session session = null;

		try {
			session = openSession();

			Chat chat = (Chat)session.get(ChatImpl.class, primaryKey);

			if (chat == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchChatException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(chat);
		}
		catch (NoSuchChatException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected Chat removeImpl(Chat chat) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(chat)) {
				chat = (Chat)session.get(
					ChatImpl.class, chat.getPrimaryKeyObj());
			}

			if (chat != null) {
				session.delete(chat);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (chat != null) {
			clearCache(chat);
		}

		return chat;
	}

	@Override
	public Chat updateImpl(Chat chat) {
		boolean isNew = chat.isNew();

		if (!(chat instanceof ChatModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(chat.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(chat);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in chat proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom Chat implementation " +
					chat.getClass());
		}

		ChatModelImpl chatModelImpl = (ChatModelImpl)chat;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (chat.getCreateDate() == null)) {
			if (serviceContext == null) {
				chat.setCreateDate(date);
			}
			else {
				chat.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!chatModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				chat.setModifiedDate(date);
			}
			else {
				chat.setModifiedDate(serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(chat);
			}
			else {
				chat = (Chat)session.merge(chat);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		dummyEntityCache.putResult(ChatImpl.class, chat, false, true);

		if (isNew) {
			chat.setNew(false);
		}

		chat.resetOriginalValues();

		return chat;
	}

	/**
	 * Returns the chat with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the chat
	 * @return the chat
	 * @throws NoSuchChatException if a chat with the primary key could not be found
	 */
	@Override
	public Chat findByPrimaryKey(Serializable primaryKey)
		throws NoSuchChatException {

		Chat chat = fetchByPrimaryKey(primaryKey);

		if (chat == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchChatException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return chat;
	}

	/**
	 * Returns the chat with the primary key or throws a <code>NoSuchChatException</code> if it could not be found.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat
	 * @throws NoSuchChatException if a chat with the primary key could not be found
	 */
	@Override
	public Chat findByPrimaryKey(String chatId) throws NoSuchChatException {
		return findByPrimaryKey((Serializable)chatId);
	}

	/**
	 * Returns the chat with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param chatId the primary key of the chat
	 * @return the chat, or <code>null</code> if a chat with the primary key could not be found
	 */
	@Override
	public Chat fetchByPrimaryKey(String chatId) {
		return fetchByPrimaryKey((Serializable)chatId);
	}

	/**
	 * Returns all the chats.
	 *
	 * @return the chats
	 */
	@Override
	public List<Chat> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<Chat> findAll(int start, int end) {
		return findAll(start, end, null);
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
	@Override
	public List<Chat> findAll(
		int start, int end, OrderByComparator<Chat> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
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
	@Override
	public List<Chat> findAll(
		int start, int end, OrderByComparator<Chat> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<Chat> list = null;

		if (useFinderCache) {
			list = (List<Chat>)dummyFinderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_CHAT);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_CHAT;

				sql = sql.concat(ChatModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<Chat>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					dummyFinderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the chats from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (Chat chat : findAll()) {
			remove(chat);
		}
	}

	/**
	 * Returns the number of chats.
	 *
	 * @return the number of chats
	 */
	@Override
	public int countAll() {
		Long count = (Long)dummyFinderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_CHAT);

				count = (Long)query.uniqueResult();

				dummyFinderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	protected EntityCache getEntityCache() {
		return dummyEntityCache;
	}

	@Override
	protected String getPKDBName() {
		return "chatId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_CHAT;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return ChatModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the chat persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class, new ChatModelArgumentsResolver(),
			MapUtil.singletonDictionary(
				"model.class.name", Chat.class.getName()));

		_valueObjectFinderCacheListThreshold = GetterUtil.getInteger(
			PropsUtil.get(PropsKeys.VALUE_OBJECT_FINDER_CACHE_LIST_THRESHOLD));

		_finderPathWithPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_setChatUtilPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		_setChatUtilPersistence(null);

		dummyEntityCache.removeCache(ChatImpl.class.getName());

		_argumentsResolverServiceRegistration.unregister();

		for (ServiceRegistration<FinderPath> serviceRegistration :
				_serviceRegistrations) {

			serviceRegistration.unregister();
		}
	}

	private void _setChatUtilPersistence(ChatPersistence chatPersistence) {
		try {
			Field field = ChatUtil.class.getDeclaredField("_persistence");

			field.setAccessible(true);

			field.set(null, chatPersistence);
		}
		catch (ReflectiveOperationException reflectiveOperationException) {
			throw new RuntimeException(reflectiveOperationException);
		}
	}

	@Override
	@Reference(
		target = ComturePersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = ComturePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = ComturePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	private BundleContext _bundleContext;

	private static final String _SQL_SELECT_CHAT = "SELECT chat FROM Chat chat";

	private static final String _SQL_COUNT_CHAT =
		"SELECT COUNT(chat) FROM Chat chat";

	private static final String _ORDER_BY_ENTITY_ALIAS = "chat.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No Chat exists with the primary key ";

	private static final Log _log = LogFactoryUtil.getLog(
		ChatPersistenceImpl.class);

	private FinderPath _createFinderPath(
		String cacheName, String methodName, String[] params,
		String[] columnNames, boolean baseModelResult) {

		FinderPath finderPath = new FinderPath(
			cacheName, methodName, params, columnNames, baseModelResult);

		if (!cacheName.equals(FINDER_CLASS_NAME_LIST_WITH_PAGINATION)) {
			_serviceRegistrations.add(
				_bundleContext.registerService(
					FinderPath.class, finderPath,
					MapUtil.singletonDictionary("cache.name", cacheName)));
		}

		return finderPath;
	}

	private Set<ServiceRegistration<FinderPath>> _serviceRegistrations =
		new HashSet<>();
	private ServiceRegistration<ArgumentsResolver>
		_argumentsResolverServiceRegistration;

	private static class ChatModelArgumentsResolver
		implements ArgumentsResolver {

		@Override
		public Object[] getArguments(
			FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn,
			boolean original) {

			String[] columnNames = finderPath.getColumnNames();

			if ((columnNames == null) || (columnNames.length == 0)) {
				if (baseModel.isNew()) {
					return new Object[0];
				}

				return null;
			}

			ChatModelImpl chatModelImpl = (ChatModelImpl)baseModel;

			long columnBitmask = chatModelImpl.getColumnBitmask();

			if (!checkColumn || (columnBitmask == 0)) {
				return _getValue(chatModelImpl, columnNames, original);
			}

			Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
				finderPath);

			if (finderPathColumnBitmask == null) {
				finderPathColumnBitmask = 0L;

				for (String columnName : columnNames) {
					finderPathColumnBitmask |= chatModelImpl.getColumnBitmask(
						columnName);
				}

				_finderPathColumnBitmasksCache.put(
					finderPath, finderPathColumnBitmask);
			}

			if ((columnBitmask & finderPathColumnBitmask) != 0) {
				return _getValue(chatModelImpl, columnNames, original);
			}

			return null;
		}

		private static Object[] _getValue(
			ChatModelImpl chatModelImpl, String[] columnNames,
			boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] = chatModelImpl.getColumnOriginalValue(
						columnName);
				}
				else {
					arguments[i] = chatModelImpl.getColumnValue(columnName);
				}
			}

			return arguments;
		}

		private static final Map<FinderPath, Long>
			_finderPathColumnBitmasksCache = new ConcurrentHashMap<>();

	}

}