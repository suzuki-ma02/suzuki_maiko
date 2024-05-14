<%@ include file="/init.jsp" %>

<liferay-portlet:actionURL portletConfiguration="<%= true %>" var="configurationActionURL" />

<aui:form action="<%= configurationActionURL %>" method="post" name="fm">
	<aui:input name="cmd" type="hidden" value="update" />

	<liferay-portlet:renderURL portletConfiguration="<%= true %>" var="configurationRenderURL" />

	<aui:input name="redirect" type="hidden" value="<%= configurationRenderURL %>" />

	<aui:fieldset>
		<aui:select label="chatbot-display" name="chatbotDisplay" value='<%=chatbotDisplay %>'>
			<aui:option label="modal" value="modal" />
			<aui:option label="page-embedding" value="pageEmbedding" />
		</aui:select>
	</aui:fieldset>
	<aui:fieldset>
		<aui:select label="chatbot-theme" name="chatbotTheme" value='<%=chatbotTheme %>'>
			<aui:option label="light" value="light" />
			<aui:option label="dark" value="dark" />
		</aui:select>
	</aui:fieldset>
	<aui:fieldset>
		<aui:select label="chatbot-chat-context" name="chatbotChatContext" value='<%=chatbotChatContext %>'>
			<aui:option label="chat-context-no" value="0" />
			<aui:option label="chat-context-one-before" value="1" />
			<aui:option label="chat-context-all" value="2" />
		</aui:select>
		<h5 class="chatbot-config-select-note"><liferay-ui:message key="chat-token-note" /></h5>
	</aui:fieldset>

	<aui:button-row>
		<aui:button type="submit" />
	</aui:button-row>
</aui:form>

<style>
.chatbot-config-select-note::before {
	content: "\26A0";
	color: orange;
  	display: inline-block;
  	font-size: x-large;
   	vertical-align: sub
}
div:has(> .chatbot-config-select-note) .form-group {
	margin-bottom: 5px !important;
}
.portlet-configuration-setup .fieldset {
	padding-left: 20px;
	padding-right: 20px;
}

</style>