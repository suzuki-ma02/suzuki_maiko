<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@ include file="/init.jsp" %>
<%@taglib uri="http://liferay.com/tld/clay" prefix="clay" %>

<%
    if(Validator.isNotNull(chatGptApiKey)) {
%>

<div id="<portlet:namespace />-root"></div>

<aui:script require="<%= mainRequire %>">
let isPage = <%=chatbotDisplay.equals("pageEmbedding") %>;
let comGptClass = ".comGPT";
if(isPage) comGptClass = ".comGPT-page";

const chatApp = main.default(
	'<portlet:namespace />-root',
	{
		chatGptApiKey: "<%=chatGptApiKey %>",
		endPoint: "<%=endPoint %>",
		modelName: "<%=modelName %>",
		chatTitle: "<%=chatTitle %>",
		charactorIcon: "<%=charactorIcon %>",
		historyChats: JSON.parse('<%=historyChatsStr %>'.replaceAll("\\", "\\\\")),
		isPage,
		darkClass: "<%=chatbotTheme.equals("dark")?"chat-dark":"" %>",
		chatbotChatContext: <%=chatbotChatContext %>
	}
);

const enterChatTitle = '<liferay-ui:message key="please-enter-chat-title" />';
const exceedCharacters = '<liferay-ui:message key="please-enter-a-title-within-75-characters" />';

document.addEventListener('mouseup', function () {
	chatApp.handleMouseUp();
});

document.addEventListener('mousemove', function (e) {
	chatApp.handleMouseMove(e);
});

document.addEventListener('mousedown', e=>{
	const {chatHeader} = chatApp;
	const {chatMore} = chatHeader;
	const {target} = e;
	
	if(!target.closest(".edit-chat-btn") && chatHeader.state.editingItem) {
		if(!target.closest(comGptClass + " .chat-history .edit-chat")) {
			const {editingItem} = chatHeader.state;
			const {textarea} = editingItem;
			const {value, defaultValue} = textarea;
			
			if(value && value.trim() != "") {
				if(value != defaultValue) {
					if(value.length > 75) {
						alert(exceedCharacters);
						textarea.focus();
					}else {
						editingItem.saveTitle(value);
						chatHeader.setEditingItem(null);
					}
				}else {
					editingItem.setState({edit:false});
					chatHeader.setEditingItem(null);
				}
			}else {
				alert(enterChatTitle);
				textarea.value = defaultValue;
				textarea.focus();
			}
		}
	}

	if(!target.closest(comGptClass + " .chat-history .dropdown-item .three-dot") && chatMore.state.display != "none") {
		if(!target.closest(".chat-more")) {
			chatMore.hideChatMore();
		}
	}
});

new Sortable(historySort, {
	animation: 150,
	ghostClass: 'blue-background-class',
	onUpdate: function(e) {
		let sortChatIdList = $(e.to).find( "li.sort-info" ).map((index, li) => li.dataset.chatId).get();
		
		Liferay.Service(
			'/comture.chat/update-sort-number-new',
			{
			    sortChatIdList
			}
		);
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