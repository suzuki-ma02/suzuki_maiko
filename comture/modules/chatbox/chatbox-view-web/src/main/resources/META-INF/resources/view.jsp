<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="jp.co.comture.chatbox.configuration.ChatBoxConfiguration"%>
<%@page import="jp.co.comture.chatbox.constants.Constants"%>
<%@ include file="/init.jsp" %>

<div id="<portlet:namespace />-root"></div>

<aui:script require="<%= mainRequire %>">
main.default(
	'<portlet:namespace />-root',
	{
		chatGptApiKey: "<%=chatGptApiKey %>",
		endPoint: "<%=endPoint %>",
		modelName: "<%=modelName %>",
		chatTitle: "<%=chatTitle %>",
		charactorIcon: "<%=charactorIcon %>",
		historyChats: JSON.parse('<%=historyChatsStr %>')
	}
);
</aui:script>