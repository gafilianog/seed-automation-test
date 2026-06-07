package dev.gafilianog.android.utils;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 16.38
 * @project seed-automation-test
 */


import dev.gafilianog.utils.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AndroidDriverManager {

    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        if (driver != null) return driver;

        String appPath = System.getProperty("user.dir") + "/" + ConfigReader.get("android.app.path");

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName(ConfigReader.get("android.device.name"));
        options.setApp(appPath);
        options.setAppPackage(ConfigReader.get("android.app.package"));
        options.setAppActivity(ConfigReader.get("android.app.activity"));
        options.setAutomationName("UiAutomator2");
        options.setNewCommandTimeout(Duration.ofSeconds(60));
        options.setAppWaitDuration(Duration.ofSeconds(30));

        try {
            driver = new AndroidDriver(
                new URL(ConfigReader.get("appium.server.url")),
                options
            );
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL", e);
        }

        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
