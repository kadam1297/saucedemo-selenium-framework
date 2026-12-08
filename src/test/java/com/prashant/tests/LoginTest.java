package com.prashant.tests;

import com.prashant.base.BaseTest;
import com.prashant.pages.LoginPage;
import com.prashant.pages.ProductsPage;
import com.prashant.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLoginShouldOpenProductsPage()
    {
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = loginPage.loginAs(
        ConfigReader.get("username"), ConfigReader.get("password"));

        Assert.assertEquals(productsPage.getTitle(), "Products");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));



    }
    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return new Object[][]{
                {"standard_user","wrong_pass","Username and password do not match"},
                {"locked_out_user","secret_sauce","Sorry, this user has been locked out"},
                {"", "secret_sauce","Username is required"},
                {"standard_user", "", "Password is required"},

        };
    }

    @Test(priority = 2, dataProvider = "invalidLogins")
    public void invalidLoginShouldShowError(String user, String pass, String expectedError)
    {
       LoginPage loginPage = new LoginPage(driver);
       loginPage.loginAs(user,pass);

       Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError), "Expected error to contain:" + expectedError);
    }

}
