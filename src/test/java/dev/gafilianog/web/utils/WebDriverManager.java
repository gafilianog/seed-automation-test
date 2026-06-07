package dev.gafilianog.web.utils;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 10.06
 * @project seed-automation-test
 */


import dev.gafilianog.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebDriverManager {

    public static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver != null) return driver;

        String browser = ConfigReader.get("browser").toLowerCase().trim();

        driver = switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("debuggerAddress", "localhost:9333");
//                options.addArguments("--start-maximized");
//                options.addArguments("--disable-notifications");
                yield new ChromeDriver(options);
            }
            case "firefox" -> throw new IllegalArgumentException("Firefox not yet supported");
            default -> throw new IllegalArgumentException("Browser not supported: " + browser);
        };

        return driver;
    }

    // not used due to browser required to launch first in logged in state
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
