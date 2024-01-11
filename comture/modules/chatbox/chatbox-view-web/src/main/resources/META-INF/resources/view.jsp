<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="jp.co.comture.chatbox.configuration.ChatBoxConfiguration"%>
<%@page import="jp.co.comture.chatbox.constants.Constants"%>
<%@ include file="/init.jsp" %>

<%--start test log --%>
<%
ChatBoxConfiguration chatBoxConfiguration2 = (ChatBoxConfiguration)renderRequest.getAttribute(ChatBoxConfiguration.class.getName());

String chatGptApiKey2 = StringPool.BLANK;
String endPoint2 = StringPool.BLANK;
String modelName2 = StringPool.BLANK;
String chatTitle2 = StringPool.BLANK;
String charactorIcon2 = StringPool.BLANK;
String historyChatsStr2 = (String)renderRequest.getAttribute(Constants.HISTORY_CHATS_STR);

if (chatBoxConfiguration2 != null) {
	chatGptApiKey2 = chatBoxConfiguration2.chatGptApiKey();
	endPoint2 = chatBoxConfiguration2.endPoint();
	modelName2 = chatBoxConfiguration2.modelName();
	chatTitle2 = chatBoxConfiguration2.chatTitle();
	charactorIcon2 = chatBoxConfiguration2.charactorIcon();
}
%>

chatGptApiKey2: <%=chatGptApiKey2 %><br>
endPoint2: <%=endPoint2 %><br>
modelName2: <%=modelName2 %><br>
chatTitle2: <%=chatTitle2 %><br>
charactorIcon2: <%=charactorIcon2 %><br>
historyChatsStr2: <%=historyChatsStr2 %><br>

<%--end test log --%>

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