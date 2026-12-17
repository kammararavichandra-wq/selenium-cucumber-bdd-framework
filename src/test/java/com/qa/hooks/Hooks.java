package com.qa.hooks;

import com.qa.factory.DriverFactory;
import com.qa.utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Hooks {

    @Before
    public void setUp() {
        WebDriver driver = DriverFactory.initDriver(
                ConfigReader.get("browser"),
                ConfigReader.getBoolean("headless"));
        driver.get(ConfigReader.get("baseUrl"));
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();
        try {
            if (scenario.isFailed() && driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                // Attach to the Cucumber HTML report
                scenario.attach(screenshot, "image/png", scenario.getName());
                // Also keep a copy in target/screenshots for Jenkins / GitHub Actions artifacts
                saveScreenshot(screenshot, scenario.getName());
            }
        } finally {
            DriverFactory.quitDriver();
        }
    }

    private void saveScreenshot(byte[] screenshot, String scenarioName) {
        try {
            Path folder = Paths.get("target", "screenshots");
            Files.createDirectories(folder);
            String fileName = scenarioName.replaceAll("[^a-zA-Z0-9]+", "_") + "_" + System.currentTimeMillis() + ".png";
            Files.write(folder.resolve(fileName), screenshot);
        } catch (IOException e) {
            System.err.println("Could not save screenshot: " + e.getMessage());
        }
    }
}
