/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package jp.co.comture.chatbox.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;ai_message&quot; database table.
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
		super("ai_message", MessageTable::new);
	}

}