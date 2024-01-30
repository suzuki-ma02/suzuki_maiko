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
 * The table class for the &quot;ai_chat&quot; database table.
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
	public final Column<ChatTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<ChatTable, Date> modifiedDate = createColumn(
		"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);

	private ChatTable() {
		super("ai_chat", ChatTable::new);
	}

}