package jp.co.comture.chatbot.view.web.portlet;

import com.liferay.frontend.js.loader.modules.extender.npm.NPMResolver;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;

import java.io.IOException;
import java.util.Map;

import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

import jp.co.comture.chatbot.configuration.ChatBotConfiguration;
import jp.co.comture.chatbot.constants.Constants;
import jp.co.comture.chatbot.service.ChatLocalService;
import jp.co.comture.chatbot.view.web.constants.ChatBotPortletKeys;

/**
 * @author zhou xinyang
 */
@Component(
	configurationPid = "jp.co.comture.chatbot.configuration.ChatBotConfiguration",
	immediate = true,
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/index.css",
		"com.liferay.portlet.header-portlet-css=/css/index-page.css",
		"com.liferay.portlet.instanceable=true",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/view.jsp",
		"javax.portlet.name=" + ChatBotPortletKeys.ChatBot,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user",
		//"javax.portlet.display-name=P1Z2 Portlet",
		"javax.portlet.init-param.config-template=/configuration.jsp"
	},
	service = Portlet.class
)
public class ChatBotPortlet extends MVCPortlet {
	
	@Reference
	private ChatLocalService chatLocalService;
	
	@Reference
	private NPMResolver _npmResolver;
	
	private static final Log _log = LogFactoryUtil.getLog(ChatBotPortlet.class);

	private volatile ChatBotConfiguration _chatBotConfiguration;
	
	@Activate
	@Modified
	protected void activate(Map<Object, Object> properties) {
		_chatBotConfiguration = ConfigurableUtil.createConfigurable(
				ChatBotConfiguration.class, properties);
	}
	
	@Override
	public void doView(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws IOException, PortletException {
		
		ThemeDisplay themeDisplay = (ThemeDisplay) renderRequest.getAttribute(WebKeys.THEME_DISPLAY);
		String historyChatsStr =chatLocalService.getHistoryChatsNew(themeDisplay.getUserId()); 
		_log.info(historyChatsStr);
		
		renderRequest.setAttribute(Constants.HISTORY_CHATS_STR, historyChatsStr);
		renderRequest.setAttribute(ChatBotConfiguration.class.getName(), _chatBotConfiguration);
		renderRequest.setAttribute("mainRequire", _npmResolver.resolveModuleName("chatbot-view-web") + " as main");
		
		super.doView(renderRequest, renderResponse);
	}
}