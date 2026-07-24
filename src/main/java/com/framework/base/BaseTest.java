package com.framework.base;

import com.framework.config.ConfigReader;
import com.framework.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.framework.listeners.TestListener;

/**
 * Parent for all test classes. Handles driver creation/teardown per test
 * method so tests can run safely in parallel (see testng.xml parallel="methods").
 */
@Listeners(TestListener.class)
public abstract class BaseTest {

    protected static final Logger LOGGER = LogManager.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
        String baseUrl = ConfigReader.baseUrl();
        if (baseUrl != null && !baseUrl.isBlank()) {
            getDriver().get(baseUrl);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}
