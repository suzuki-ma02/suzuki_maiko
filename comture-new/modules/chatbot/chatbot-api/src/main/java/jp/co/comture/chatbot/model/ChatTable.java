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

package jp.co.comture.chatbot.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;ai_chat_new&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Chat
 * @generated
 */
public class ChatTable extends BaseTable<ChatTable> {

	public static final ChatTable INSTANCE = new ChatTable();

	public final Column<ChatTable, String> chatId = createColumn(
		"chatId", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
	public final Column<ChatTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<ChatTable, String> title = createColumn(
		"title", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<ChatTable, Integer> sortNumber = createColumn(
		"sortNumber", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<ChatTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<ChatTable, Date> modifiedDate = createColumn(
		"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);

	private ChatTable() {
		super("ai_chat_new", ChatTable::new);
	}

}