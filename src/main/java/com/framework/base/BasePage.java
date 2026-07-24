package com.framework.base;

import com.framework.utils.ElementUtils;
import com.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * Parent for all Page Object classes. Extend this, call
 * PageFactory.initElements in your subclass constructor if you prefer
 * @FindBy fields, or just use the inherited helper methods with By locators.
 */
public abstract class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    protected void click(By locator) {
        ElementUtils.click(driver, locator);
    }

    protected void type(By locator, String text) {
        ElementUtils.type(driver, locator, text);
    }

    protected String getText(By locator) {
        return ElementUtils.getText(driver, locator);
    }

    protected boolean isDisplayed(By locator) {
        return ElementUtils.isDisplayed(driver, locator);
    }

    protected void waitForVisible(By locator) {
        WaitUtils.waitForVisible(driver, locator);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
