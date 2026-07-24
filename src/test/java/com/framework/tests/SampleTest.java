package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.SamplePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Placeholder test demonstrating framework usage. Replace with real tests;
 * this class only exists to prove the wiring (driver, page object, waits,
 * reporting, screenshot-on-failure) works end to end.
 */
public class SampleTest extends BaseTest {

    @Test(description = "Verifies the base page loads and its search box is visible")
    public void searchBoxIsDisplayed() {
        SamplePage page = new SamplePage(getDriver());
        Assert.assertTrue(page.isSearchBoxDisplayed(), "Search box should be visible on load");
    }
}
