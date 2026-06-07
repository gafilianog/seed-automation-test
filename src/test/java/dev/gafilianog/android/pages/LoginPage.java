package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.09
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.LoginLocator;
import dev.gafilianog.utils.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    public LoginPage(AndroidDriver driver) {
        super(
            driver,
            LoginLocator.BTN_LOGIN
        );
    }

    public void doLogin() {
        doLogin(
            ConfigReader.get("android.app.default_username"),
            ConfigReader.get("android.app.default_password")
        );
    }

    public void doLogin(String username, String password) {
        type(LoginLocator.INPUT_USERNAME, username);
        type(LoginLocator.INPUT_PASSWORD, password);
        click(LoginLocator.BTN_LOGIN);
    }
}
