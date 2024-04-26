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

	<aui:button-row>
		<aui:button type="submit" />
	</aui:button-row>
</aui:form>