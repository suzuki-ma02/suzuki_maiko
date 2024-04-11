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
 * The table class for the &quot;ai_message_new&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Message
 * @generated
 */
public class MessageTable extends BaseTable<MessageTable> {

	public static final MessageTable INSTANCE = new MessageTable();

	public final Column<MessageTable, String> messageId = createColumn(
		"messageId", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
	public final Column<MessageTable, String> openAiMessageId = createColumn(
		"openAiMessageId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<MessageTable, String> chatId = createColumn(
		"chatId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<MessageTable, Boolean> isBot = createColumn(
		"isBot", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
	public final Column<MessageTable, String> content = createColumn(
		"content", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<MessageTable, Double> token = createColumn(
		"token", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<MessageTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);

	private MessageTable() {
		super("ai_message_new", MessageTable::new);
	}

}