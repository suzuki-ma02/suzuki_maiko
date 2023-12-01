package jp.co.comture.chatbox.service.configuration;

import java.util.Map;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;

@Component(
	immediate = true, configurationPid = "jp.co.comture.chatbox.service.configuration.ChatBoxConfiguration",
	service = ChatBoxConfigurationHelper.class
)
public class ChatBoxConfigurationHelper {

	private volatile ChatBoxConfiguration _config;
	
	private volatile String chatGptApiKey;
	private volatile String endPoint;
	private volatile String modelName;
	private volatile String charactorIcon;
	
	public void setChatGptApiKey(String chatGptApiKey) {
		this.chatGptApiKey = chatGptApiKey;
	}
	
	public String getChatGptApiKey() {
		return chatGptApiKey;
	}
	
	public void setEndPoint(String endPoint) {
		this.endPoint = endPoint;
	}
	
	public String getEndPoint() {
		return endPoint;
	}
	
	public void setModelName(String modelName) {
		this.modelName = modelName;
	}
	
	public String getModelName() {
		return modelName;
	}
	
	public void setCharactorIcon(String charactorIcon) {
		this.charactorIcon = charactorIcon;
	}
	
	public String getCharactorIcon() {
		return charactorIcon;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) throws PortalException {
		_config = ConfigurableUtil.createConfigurable(ChatBoxConfiguration.class, properties);
		this.chatGptApiKey = _config.chatGptApiKey();
		this.endPoint = _config.endPoint();
		this.modelName = _config.modelName();
		this.charactorIcon = _config.charactorIcon();
	}
}
