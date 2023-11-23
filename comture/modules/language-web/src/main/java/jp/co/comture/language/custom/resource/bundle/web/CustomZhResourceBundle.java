package jp.co.comture.language.custom.resource.bundle.web;

import com.liferay.portal.kernel.language.UTF8Control;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Enumeration;
import java.util.ResourceBundle;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;

/**
 * @author linwenhai
 */
@Component(immediate = true, property = { "language.id=zh_CN" }, service = ResourceBundle.class)
public class CustomZhResourceBundle extends ResourceBundle {

	private static final Log _log = LogFactoryUtil.getLog(CustomZhResourceBundle.class);

	private final ResourceBundle _resourceBundle = ResourceBundle.getBundle("content.Language_zh",
			UTF8Control.INSTANCE);

	@Activate
	public void activate() {
		if (_log.isInfoEnabled()) {
			_log.info("Blade Zh Resource Bundle Deployed!");
		}
	}

	@Override
	public Enumeration<String> getKeys() {
		return _resourceBundle.getKeys();
	}

	@Override
	protected Object handleGetObject(String key) {
		return _resourceBundle.getObject(key);
	}
}