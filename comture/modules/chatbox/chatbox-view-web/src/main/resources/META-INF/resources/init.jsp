<%@page import="jp.co.comture.chatbox.constants.Constants"%>
<%@page import="jp.co.comture.chatbox.view.web.constants.ConfigConstants"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="jp.co.comture.chatbox.configuration.ChatBoxConfiguration"%>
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

ChatBoxConfiguration chatBoxConfiguration = (ChatBoxConfiguration)renderRequest.getAttribute(ChatBoxConfiguration.class.getName());

String chatGptApiKey = StringPool.BLANK;
String endPoint = StringPool.BLANK;
String modelName = StringPool.BLANK;
String chatTitle = StringPool.BLANK;
String charactorIcon = StringPool.BLANK;
String historyChatsStr = (String)renderRequest.getAttribute(Constants.HISTORY_CHATS_STR);

if (chatBoxConfiguration != null) {
	
	chatGptApiKey = chatBoxConfiguration.chatGptApiKey();
	
	endPoint = chatBoxConfiguration.endPoint();
	if(Validator.isNull(endPoint)) endPoint = ConfigConstants.endPointDefault;
	
	modelName = chatBoxConfiguration.modelName();
	if(Validator.isNull(modelName)) modelName = ConfigConstants.modelNameDefault;
	
	chatTitle = chatBoxConfiguration.chatTitle();
	if(Validator.isNull(chatTitle)) chatTitle = ConfigConstants.chatTitleDefault;
	
	charactorIcon = chatBoxConfiguration.charactorIcon();
	if(Validator.isNull(charactorIcon)) charactorIcon = ConfigConstants.charactorIconDefault;
}
%>