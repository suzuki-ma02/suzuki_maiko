<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="jp.co.comture.chatbox.service.configuration.ChatBoxConfiguration"%>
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

String charactorIcon = StringPool.BLANK;

if (chatBoxConfiguration != null) {
	charactorIcon = chatBoxConfiguration.charactorIcon();
}
%>
