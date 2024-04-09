package jp.co.comture.chatbot.constants;

import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.OrderByComparatorFactoryUtil;

import jp.co.comture.chatbot.model.Chat;

public class Constants {
	public static final String COLUMN_USER_ID = "userId";
	public static final String COLUMN_CHAT_ID = "chatId";
	public static final String HISTORY_CHATS_STR = "historyChatsStr";
	public static final OrderByComparator<Chat> ORDER_BY_SORT_NUMBER_ASC = OrderByComparatorFactoryUtil.create("ai_chat", "sortNumber", true);

}
