package dev.gafilianog.hooks;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 20.55
 * @project seed-automation-test
 */


import dev.gafilianog.android.utils.AndroidDriverManager;
import dev.gafilianog.web.utils.WebDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before("@web")
    public void setUpWeb(Scenario scenario) {
        WebDriverManager.getDriver();
    }

    @Before("@android")
    public void setUpAndroid(Scenario scenario) {
        AndroidDriverManager.getDriver();
    }

    @After("@web")
    public void tearDownWeb(Scenario scenario) {
        WebDriverManager.quitDriver();
    }

    @After("@android")
    public void tearDownAndroid(Scenario scenario) {
        AndroidDriverManager.quitDriver();
    }
}
