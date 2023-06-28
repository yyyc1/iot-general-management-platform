package org.springblade.oauth2;
import org.springblade.common.constant.IOTAppConstant;
import org.springblade.core.cloud.client.BladeCloudApplication;
import org.springblade.core.launch.BladeApplication;
import org.springblade.core.launch.constant.AppConstant;

/**
 * 启动：Sa-OAuth2 Server端
 */
@BladeCloudApplication
public class SaOAuth2ServerApplication {
	public static void main(String[] args) {
		BladeApplication.run(IOTAppConstant.APPLICATION_OAUTH2,SaOAuth2ServerApplication.class, args);
		System.out.println("\nSa-Token-OAuth Server 端启动成功");
	}
}
