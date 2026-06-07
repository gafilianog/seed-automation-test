package dev.gafilianog.web.pages;

import dev.gafilianog.web.locators.HomeLocator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(
            driver,
            HomeLocator.BIBIT_LOGO
        );
    }

    public void navigateToExplore() {
        assertElementPresent(HomeLocator.NAV_BAR, "Navbar not found — user may not be logged in");
        click(HomeLocator.MENU_EXPLORE);
    }

    public void navigateToHome() {
        assertElementPresent(HomeLocator.NAV_BAR, "Navbar not found — user may not be logged in");
        click(HomeLocator.MENU_HOME);
    }
}
