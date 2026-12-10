package com.prashant.tests;

import com.prashant.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class DropdownTableTest extends BaseTest {
    @Test
    public void handleDropdown(){
        driver.get("https://the-internet.herokuapp.com/dropdown");
        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select dropdown = new Select(dropdownElement);

        dropdown.selectByVisibleText("Option 1");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1");

        dropdown.selectByValue("2");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 2");

        dropdown.selectByIndex(1);
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1");

        List<WebElement> options = dropdown.getOptions();
        Assert.assertEquals(options.size(),3);
        for(WebElement option:options){
            System.out.println(option.getText());
        }
        Assert.assertFalse(dropdown.isMultiple());
    }

    @Test
    public void handleWebTable(){
        driver.get("https://the-internet.herokuapp.com/tables");
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));
        List<WebElement> cols = driver.findElements(By.xpath("//table[@id='table1']/thead/tr/th"));
        Assert.assertEquals(rows.size(),4);
        Assert.assertEquals(cols.size(),6);

        for (WebElement row:rows){
            List<WebElement> cells = row.findElements(By.tagName("td"));
            System.out.println(cells.get(0).getText()+"|" +cells.get(1).getText()+"|" +cells.get(2).getText()+"|" +cells.get(3).getText());

        }

        String lastName = "Doe";
        String email = driver.findElement(By.xpath("//table[@id='table1']//td[text()='" + lastName + "']/following-sibling::td[2]")).getText();
        Assert.assertEquals(email, "jdoe@hotmail.com");

        double max = 0;
        String maxName = "";
        for(WebElement row:rows){
            List<WebElement> cells = row.findElements(By.tagName("td"));
            double due = Double.parseDouble(cells.get(3).getText().replace("$",""));
            if(due>max){
                max = due;
                maxName = cells.get(1).getText() + " " + cells.get(0).getText();

            }
        }
        System.out.println("Highest due:" + maxName + "=$" + max);
        Assert.assertEquals(maxName, "Jason Doe");

    }

    @Test
    public void javascriptExecutorDemo(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        driver.get("https://the-internet.herokuapp.com/large");
        String title = (String) js.executeScript("return document.title");
        Assert.assertEquals(title, "The Internet");

        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
        double scrolled = ((Number) js.executeScript("return window.pageYOffset;")).doubleValue();
        Assert.assertTrue(scrolled > 0);

        WebElement table = driver.findElement(By.id("large-table"));
        js.executeScript("arguments[0].scrollIntoView(true);", table);

        driver.get("https://the-internet.herokuapp.com/checkboxes");
        WebElement firstBox = driver.findElements(By.cssSelector("#checkboxes input")).get(0);
        Assert.assertFalse(firstBox.isSelected());
        js.executeScript("arguments[0].click();", firstBox);
        Assert.assertTrue(firstBox.isSelected());

    }

    @Test
    public void fileUpload(){
        driver.get("https://the-internet.herokuapp.com/upload");
        String filePath = System.getProperty("user.dir") + "/src/test/resources/upload-test.txt";
        driver.findElement(By.id("file-upload")).sendKeys(filePath);
        driver.findElement(By.id("file-submit")).click();

        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "File Uploaded!");
        Assert.assertEquals(driver.findElement(By.id("uploaded-files")).getText(), "upload-test.txt");

    }
}
