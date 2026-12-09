package com.prashant.tests;

import com.prashant.base.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class WindowAlertTest extends BaseTest{
    @Test
    public void switchToWindow()
    {
        driver.get("https://the-internet.herokuapp.com/windows");
        String parent = driver.getWindowHandle();
        driver.findElement(By.linkText("Click Here")).click();
        Set<String> all = driver.getWindowHandles();
        for(String handle : all){
            if(!handle.equals(parent)){
                driver.switchTo().window(handle);
            }
        }
        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(),"New Window");

        driver.close();
        driver.switchTo().window(parent);
        Assert.assertTrue(driver.getTitle().contains("The Internet"));

    }

    @Test
    public void handleAlerts(){
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By result = By.id("result");

        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert.getText(), "I am a JS Alert");
        alert.accept();
        Assert.assertEquals(driver.findElement(result).getText(), "You successfully clicked an alert");

        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
        Assert.assertEquals(driver.findElement(result).getText(), "You clicked: Cancel");

        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        prompt.sendKeys("Prashant");
        prompt.accept();
        Assert.assertEquals(driver.findElement(result).getText(), "You entered: Prashant");


    }

    @Test
    public void handleNestedFrames(){
        driver.get("https://the-internet.herokuapp.com/nested_frames");

        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-left");
        Assert.assertEquals(driver.findElement(By.tagName("body")).getText().trim(),"LEFT");

        driver.switchTo().parentFrame();
        driver.switchTo().frame("frame-middle");
        Assert.assertEquals(driver.findElement(By.id("content")).getText(),"MIDDLE");

        driver.switchTo().defaultContent();
        driver.switchTo().frame("frame-bottom");
        Assert.assertEquals(driver.findElement(By.tagName("body")).getText().trim(),"BOTTOM");

    }

    @Test
    public void mouseAndKeyboardActions(){
        Actions actions = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/hovers");
        WebElement firstImage = driver.findElements(By.cssSelector(".figure")).get(0);
        actions.moveToElement(firstImage).perform();
        WebElement caption = firstImage.findElement(By.cssSelector(".figcaption h5"));
        Assert.assertTrue(caption.isDisplayed());
        Assert.assertEquals(caption.getText(), "name: user1");


        driver.get("https://the-internet.herokuapp.com/context_menu");
        actions.contextClick(driver.findElement(By.id("hot-spot"))).perform();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert.getText(),"You selected a context menu");
        alert.accept();

        driver.get("https://the-internet.herokuapp.com/key_presses");
        actions.sendKeys(Keys.ENTER).perform();
        Assert.assertEquals(driver.findElement(By.id("result")).getText(), "You entered: ENTER");
    }
}
