package dev.gafilianog.web.locators;

import org.openqa.selenium.By;

public final class HomeLocator {

    private HomeLocator() {}

    public static final By BIBIT_LOGO = By.xpath("//picture[contains(@class,'bibit-logo')]");
    public static final By NAV_BAR = By.xpath("//div[@id='bit-tabbar']");
    public static final By MENU_EXPLORE = By.xpath("//div[@data-testid='tabbar-explore']");
    public static final By MENU_HOME = By.xpath("//div[@data-testid='tabbar-home']");
}
