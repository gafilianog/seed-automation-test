package dev.gafilianog.android.locators;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.02
 * @project seed-automation-test
 */


import org.openqa.selenium.By;

public final class LoginLocator {

    private LoginLocator() {}

    public static final By INPUT_USERNAME = By.id("com.saucelabs.mydemoapp.android:id/nameET");
    public static final By INPUT_PASSWORD = By.id("com.saucelabs.mydemoapp.android:id/passwordET");
    public static final By BTN_LOGIN = By.id("com.saucelabs.mydemoapp.android:id/loginBtn");
}
