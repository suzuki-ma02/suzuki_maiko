<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="jp.co.comture.chatbox.configuration.ChatBoxConfiguration"%>
<%@page import="jp.co.comture.chatbox.constants.Constants"%>
<%@ include file="/init.jsp" %>
<%@taglib uri="http://liferay.com/tld/clay" prefix="clay" %>

<%
    if(Validator.isNotNull(chatGptApiKey)) {
%>

<div id="<portlet:namespace />-root"></div>

<aui:script require="<%= mainRequire %>">
const chatApp = main.default(
	'<portlet:namespace />-root',
	{
		chatGptApiKey: "<%=chatGptApiKey %>",
		endPoint: "<%=endPoint %>",
		modelName: "<%=modelName %>",
		chatTitle: "<%=chatTitle %>",
		charactorIcon: "<%=charactorIcon %>",
		historyChats: JSON.parse('<%=historyChatsStr %>'.replaceAll("\n", "\\n"))
	}
);

const enterChatTitle = '<liferay-ui:message key="please-enter-chat-title" />';
const exceedCharacters = '<liferay-ui:message key="please-enter-a-title-within-75-characters" />';
document.addEventListener('click', e=>{
	const {cardHeader} = chatApp;
	const {chatMore} = cardHeader;
	const {target} = e;
	
	if(!target.closest(".three-dot") && chatMore.state.display != "none") {
		
		if(!target.closest(".chat-more")) {
			chatMore.hideChatMore();
		}
	}
	
	if(!target.closest(".edit-chat-btn") && cardHeader.state.editingItem) {
		if(!target.closest(".edit-chat textarea")) {
			const {editingItem} = cardHeader.state;
			const {textarea} = editingItem;
			const {value, defaultValue} = textarea;
			
			if(value && value.trim() != "") {
				if(value != defaultValue) {
					if(value.length > 75) {
						alert(exceedCharacters);
						textarea.focus();
					}else {
						editingItem.saveTitle(value);
						cardHeader.setEditingItem(null);
					}
				}else {
					editingItem.setState({edit:false});
					cardHeader.setEditingItem(null);
				}
			}else {
				alert(enterChatTitle);
				textarea.value = defaultValue;
				textarea.focus();
			}
		}
	}
});
</aui:script>

<%
    }else{
%>

<clay:alert
	message="please-set-chat-api-key"
	displayType="danger"
	title="Error"
/>

<%} %>