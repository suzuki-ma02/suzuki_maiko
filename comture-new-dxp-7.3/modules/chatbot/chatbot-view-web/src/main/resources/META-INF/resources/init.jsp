<%@page import="jp.co.comture.chatbot.constants.Constants"%>
<%@page import="jp.co.comture.chatbot.configuration.constants.ConfigConstants"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="jp.co.comture.chatbot.configuration.ChatBotConfiguration"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %><%@
taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %><%@
taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %><%@
taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>

<liferay-theme:defineObjects />

<portlet:defineObjects />

<%
String mainRequire = (String)renderRequest.getAttribute("mainRequire");

ChatBotConfiguration chatBotConfiguration = (ChatBotConfiguration)renderRequest.getAttribute(ChatBotConfiguration.class.getName());

String chatGptApiKey = StringPool.BLANK;
String endPoint = StringPool.BLANK;
String modelName = StringPool.BLANK;
String chatTitle = StringPool.BLANK;
String charactorIcon = StringPool.BLANK;
String historyChatsStr = (String)renderRequest.getAttribute(Constants.HISTORY_CHATS_STR);

if (chatBotConfiguration != null) {
	
	chatGptApiKey = chatBotConfiguration.chatGptApiKey();
	
	endPoint = chatBotConfiguration.endPoint();
	if(Validator.isNull(endPoint)) endPoint = ConfigConstants.endPointDefault;
	
	modelName = chatBotConfiguration.modelName();
	if(Validator.isNull(modelName)) modelName = ConfigConstants.modelNameDefault;
	
	chatTitle = chatBotConfiguration.chatTitle();
	if(Validator.isNull(chatTitle)) chatTitle = ConfigConstants.chatTitleDefault;
	
	charactorIcon = chatBotConfiguration.charactorIcon();
	if(Validator.isNull(charactorIcon)) charactorIcon = ConfigConstants.charactorIconDefault;
}

String chatbotDisplay = (String)portletPreferences.getValue("chatbotDisplay", "modal");
String chatbotTheme = (String)portletPreferences.getValue("chatbotTheme", "light");
String chatbotChatContext = (String)portletPreferences.getValue("chatbotChatContext", "1");
%>