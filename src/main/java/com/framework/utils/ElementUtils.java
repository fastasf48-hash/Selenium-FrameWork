package com.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Common element interactions with built-in explicit waits, plus JS fallbacks
 * for elements that don't behave under normal Selenium clicks/sends.
 */
public final class ElementUtils {

    private ElementUtils() {
    }

    public static void click(WebDriver driver, By locator) {
        WaitUtils.waitForClickable(driver, locator).click();
    }

    public static void jsClick(WebDriver driver, By locator) {
        WebElement element = WaitUtils.waitForVisible(driver, locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public static void type(WebDriver driver, By locator, String text) {
        WebElement element = WaitUtils.waitForVisible(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    public static String getText(WebDriver driver, By locator) {
        return WaitUtils.waitForVisible(driver, locator).getText();
    }

    public static String getAttribute(WebDriver driver, By locator, String attribute) {
        return WaitUtils.waitForVisible(driver, locator).getAttribute(attribute);
    }

    public static boolean isDisplayed(WebDriver driver, By locator) {
        try {
            return WaitUtils.waitForVisible(driver, locator, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public static void selectByVisibleText(WebDriver driver, By locator, String text) {
        new Select(WaitUtils.waitForVisible(driver, locator)).selectByVisibleText(text);
    }

    public static void selectByValue(WebDriver driver, By locator, String value) {
        new Select(WaitUtils.waitForVisible(driver, locator)).selectByValue(value);
    }

    public static void hover(WebDriver driver, By locator) {
        WebElement element = WaitUtils.waitForVisible(driver, locator);
        new Actions(driver).moveToElement(element).perform();
    }

    public static void scrollIntoView(WebDriver driver, By locator) {
        WebElement element = WaitUtils.waitForPresent(driver, locator) ? driver.findElement(locator) : null;
        if (element != null) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        }
    }

    public static List<String> getTextFromElements(WebDriver driver, By locator) {
        return driver.findElements(locator).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}
