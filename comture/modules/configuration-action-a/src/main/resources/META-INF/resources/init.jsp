<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="configuration.action.a.portlet.MessageDisplayConfigurationA"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %><%@
taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %><%@
taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %><%@
taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>

<liferay-theme:defineObjects />

<portlet:defineObjects />

<%
MessageDisplayConfigurationA messageDisplayConfigurationA = (MessageDisplayConfigurationA)renderRequest.getAttribute(MessageDisplayConfigurationA.class.getName());

String fontFamily = StringPool.BLANK;
String fontColor = StringPool.BLANK;
String fontSize = StringPool.BLANK;

if (messageDisplayConfigurationA != null) {
	fontFamily = messageDisplayConfigurationA.fontFamily();
	
	fontColor = messageDisplayConfigurationA.fontColor();

	fontSize = String.valueOf(messageDisplayConfigurationA.fontSize());
}
%>