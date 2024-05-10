package jp.co.comture.chatbot.view.web.portlet.action;

import com.liferay.portal.kernel.portlet.ConfigurationAction;
import com.liferay.portal.kernel.portlet.DefaultConfigurationAction;
import com.liferay.portal.kernel.util.ParamUtil;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletConfig;

import org.osgi.service.component.annotations.Component;

import jp.co.comture.chatbot.view.web.constants.ChatBotPortletKeys;

@Component(
	property = "javax.portlet.name=" + ChatBotPortletKeys.ChatBot,
	service = ConfigurationAction.class
)
public class ChatBotConfigurationAction extends DefaultConfigurationAction {

	@Override
	public void processAction(PortletConfig portletConfig, ActionRequest actionRequest,	ActionResponse actionResponse)
		throws Exception {

		setPreference(actionRequest, "chatbotDisplay", ParamUtil.getString(actionRequest, "chatbotDisplay", "modal"));
		setPreference(actionRequest, "chatbotTheme", ParamUtil.getString(actionRequest, "chatbotTheme", "light"));
		setPreference(actionRequest, "chatbotChatContext", ParamUtil.getString(actionRequest, "chatbotChatContext", "1"));

		super.processAction(portletConfig, actionRequest, actionResponse);
	}
}
