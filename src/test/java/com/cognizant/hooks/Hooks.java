package com.cognizant.hooks;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.cognizant.utils.DriverManager;
import com.cognizant.utils.ExtentTestManager;
import com.cognizant.utils.ExtentLogger;
import com.cognizant.utils.ExtentManager;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.Base64;

public class Hooks {

    @Before
    public void launchBrowser(Scenario scenario) {
        ExtentTestManager.startTest(scenario.getName());
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
    }

    @AfterStep
    public void afterEachStep() {
        WebDriver driver = DriverManager.getDriver();

        // Use step name stored by ExtentLogger
        String stepName = ExtentLogger.getStep();

        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        String base64Screenshot = Base64.getEncoder().encodeToString(screenshot);

        ExtentTestManager.getTest().info(stepName,
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
    }

    @After
    public void closeBrowser(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();

        if (driver != null) {
            driver.quit();
        }

        if (scenario.isFailed()) {
            ExtentTestManager.getTest().log(Status.FAIL, "Scenario Failed");
        } else {
            ExtentTestManager.getTest().log(Status.PASS, "Scenario Passed");
        }
    }
    
	@AfterAll
	public static void tearDown() {
		ExtentManager.getInstance().flush();
	}
}
