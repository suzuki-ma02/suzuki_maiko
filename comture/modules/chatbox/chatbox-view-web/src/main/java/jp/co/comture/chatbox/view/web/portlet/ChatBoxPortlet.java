package jp.co.comture.chatbox.view.web.portlet;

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

import jp.co.comture.chatbox.configuration.ChatBoxConfiguration;
import jp.co.comture.chatbox.constants.Constants;
import jp.co.comture.chatbox.service.ChatLocalService;
import jp.co.comture.chatbox.view.web.constants.ChatBoxPortletKeys;


/**
 * @author zhou xinyang
 */
@Component(
	configurationPid = "jp.co.comture.chatbox.configuration.ChatBoxConfiguration",
	immediate = true,
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/index.css",
		"com.liferay.portlet.instanceable=true",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/view.jsp",
		"javax.portlet.name=" + ChatBoxPortletKeys.ChatBox,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class ChatBoxPortlet extends MVCPortlet {

	private static final Log _log = LogFactoryUtil.getLog(ChatBoxPortlet.class);

	@Override
	public void doView(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws IOException, PortletException {
		
		ThemeDisplay themeDisplay = (ThemeDisplay) renderRequest.getAttribute(WebKeys.THEME_DISPLAY);

		String historyChatsStr =chatLocalService.getHistoryChats(themeDisplay.getUserId()); 
		
		renderRequest.setAttribute(Constants.HISTORY_CHATS_STR, historyChatsStr);
		renderRequest.setAttribute(ChatBoxConfiguration.class.getName(), _chatBoxConfiguration);
		renderRequest.setAttribute("mainRequire", _npmResolver.resolveModuleName("chatbox-view-web") + " as main");

		//start test log
		_log.info(_chatBoxConfiguration.chatGptApiKey());
		_log.info(_chatBoxConfiguration.endPoint());
		_log.info(_chatBoxConfiguration.modelName());
		_log.info(_chatBoxConfiguration.chatTitle());
		_log.info(_chatBoxConfiguration.charactorIcon());
		_log.info(historyChatsStr);
		//end test log
		
		super.doView(renderRequest, renderResponse);
	}

	private volatile ChatBoxConfiguration _chatBoxConfiguration;
	
	@Activate
	@Modified
	protected void activate(Map<Object, Object> properties) {
		_chatBoxConfiguration = ConfigurableUtil.createConfigurable(
				ChatBoxConfiguration.class, properties);
	}

	@Reference
	private NPMResolver _npmResolver;
	
	@Reference
	private ChatLocalService chatLocalService;
}