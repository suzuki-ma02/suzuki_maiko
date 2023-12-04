package configuration.action.a.portlet;

import configuration.action.a.constants.ConfigurationActionAPortletKeys;

import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;

import java.io.IOException;
import java.util.Map;

import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

/**
 * @author zhou xinyang
 */
@Component(
	configurationPid = "configuration.action.a.portlet.MessageDisplayConfigurationA",
	immediate = true,
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/main.css",
		"com.liferay.portlet.instanceable=true",
		"javax.portlet.display-name=ConfigurationActionA",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/view.jsp",
		"javax.portlet.name=" + ConfigurationActionAPortletKeys.CONFIGURATIONACTIONA,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class ConfigurationActionAPortlet extends MVCPortlet {
	
	@Override
	public void doView(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws IOException, PortletException {

		if (_log.isInfoEnabled()) {
			_log.info("Blade Message Portlet render");
		}

		renderRequest.setAttribute(
			MessageDisplayConfigurationA.class.getName(),
			_messageDisplayConfigurationA);

		super.doView(renderRequest, renderResponse);
	}

	@Activate
	@Modified
	protected void activate(Map<Object, Object> properties) {
		_messageDisplayConfigurationA = ConfigurableUtil.createConfigurable(
			MessageDisplayConfigurationA.class, properties);
	}

	private static final Log _log = LogFactoryUtil.getLog(
		ConfigurationActionAPortlet.class);

	private volatile MessageDisplayConfigurationA _messageDisplayConfigurationA;

}