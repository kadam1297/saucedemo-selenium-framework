package com.prashant.base;

import com.prashant.utils.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
        ChromeOptions options = new ChromeOptions();
        if(Boolean.parseBoolean(ConfigReader.get("headless"))){
            options.addArguments("--headless");

        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get(ConfigReader.get("baseUrl"));

    }

    @AfterMethod
    public void tearDown(ITestResult testResult)
    {
        if (testResult.getStatus() == ITestResult.FAILURE) {
            takeScreenshot(testResult.getName());

        }
        if(driver != null) {
            driver.quit();
        }
    }
    public void takeScreenshot(String testName)
    {
        try{
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path dest = Path.of("screenshots", testName+".png");
            Files.createDirectories(dest.getParent());
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);

        }
        catch (Exception e){
            System.out.println("Screenshot error" + e.getMessage());
        }
    }
}
