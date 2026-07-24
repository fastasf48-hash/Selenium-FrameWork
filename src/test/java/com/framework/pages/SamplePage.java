package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Example Page Object showing the intended pattern: locators as constants,
 * behavior as methods, no assertions here (assertions belong in the test class).
 */
public class SamplePage extends BasePage {

    private final By searchBox = By.name("q");
    private final By searchButton = By.name("btnK");

    public SamplePage(WebDriver driver) {
        super(driver);
    }

    public SamplePage search(String term) {
        type(searchBox, term);
        return this;
    }

    public boolean isSearchBoxDisplayed() {
        return isDisplayed(searchBox);
    }
}
