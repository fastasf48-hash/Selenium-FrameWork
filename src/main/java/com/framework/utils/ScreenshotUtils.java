package com.framework.utils;

import com.framework.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures screenshots to the configured directory. Typically called from a
 * TestNG listener on test failure, or manually from a test/page object.
 */
public final class ScreenshotUtils {

    private static final Logger LOGGER = LogManager.getLogger(ScreenshotUtils.class);
    private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtils() {
    }

    /**
     * Saves a screenshot named "{testName}_{timestamp}.png" and returns the file path,
     * or null if capture failed.
     */
    public static String capture(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }
        try {
            String dir = ConfigReader.get("screenshot.dir", "screenshots");
            Files.createDirectories(Path.of(dir));

            String fileName = testName + "_" + LocalDateTime.now().format(TIMESTAMP) + ".png";
            Path destination = Path.of(dir, fileName);

            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), destination);

            LOGGER.info("Screenshot saved: {}", destination);
            return destination.toString();
        } catch (IOException e) {
            LOGGER.error("Failed to capture screenshot for {}", testName, e);
            return null;
        }
    }
}
