package com.demo.hooks;

import com.demo.framework.driver.DriverFactory;
import com.demo.framework.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before
    public void openBrowser() {
        DriverManager.setDriver(DriverFactory.createDriver());
    }

    // Higher order runs FIRST for @After — so this happens before the browser closes.
    @After(order = 2)
    public void screenshotOnFailure(Scenario scenario) {
        if (!scenario.isFailed()) {
            return;
        }
        try {
            byte[] image = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(image, "image/png", scenario.getName());
        } catch (Exception e) {
            // A failed screenshot must never hide the real test failure.
            System.out.println("Could not capture screenshot: " + e.getMessage());
        }
    }

    @After(order = 1)
    public void closeBrowser() {
        DriverManager.quitDriver();
    }
}
