package com.paramount.tests;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.paramount.base.Base;
import com.paramount.pages.HomePage;
import com.paramount.pages.LoginPage;

/* 
 rashmisathe@gmail.com 
 Rashmi@123 */ 

public class Login extends Base{
	
	WebDriver driver;
	@BeforeMethod
	public void setup() throws IOException
	{
	    loadPropertiesFile();

	    driver = initializeBrowserAndOpenApplication(
	            prop.getProperty("browserName"),
	            prop.getProperty("url"));

	    HomePage homePage = new HomePage(driver);

	    homePage.clickOnMyAccount();
	    homePage.selectLoginOption();
	}
	
	@Test(priority = 1)
	public void verifyLoginWithValidCredentials()
	{
	    HomePage homePage = new HomePage(driver);
	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.performLogin(
	            prop.getProperty("validEmail"),
	            prop.getProperty("validPassword"));

	    String actualTitle = driver.findElement(By.xpath("//h2[text()='My Account']")).getText();

	    Assert.assertEquals(actualTitle, "My Account");
	}

	@Test(priority = 2)
	public void verifyLoginWithValidUsernameInvalidPassword()
	{
	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.performLogin(
	            prop.getProperty("validEmail"),
	            prop.getProperty("invalidPassword"));

	    Assert.assertTrue(
	            loginPage.retrieveEmailPasswordotMatchingWarningMessageText()
	            .contains(prop.getProperty("emailPasswordNoMatchWarning")));
	}

	@Test(priority = 3)
	public void verifyLoginWithInvalidUsernameValidPassword()
	{
	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.performLogin(
	            prop.getProperty("invalidEmail"),
	            prop.getProperty("validPassword"));

	    Assert.assertTrue(
	            loginPage.retrieveEmailPasswordotMatchingWarningMessageText()
	            .contains(prop.getProperty("emailPasswordNoMatchWarning")));
	}

	@Test(priority = 4)
	public void verifyLoginWithInvalidCredentials()
	{
	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.performLogin(
	            prop.getProperty("invalidEmail"),
	            prop.getProperty("invalidPassword"));

	    Assert.assertTrue(
	            loginPage.retrieveEmailPasswordotMatchingWarningMessageText()
	            .contains(prop.getProperty("emailPasswordNoMatchWarning")));
	}
	
	@Test(priority = 5)
	public void verifyLoginWithEmptyCredentials()
	{
	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.performLogin("", "");

	    Assert.assertTrue(
	            loginPage.retrieveEmailPasswordotMatchingWarningMessageText()
	            .contains(prop.getProperty("emailPasswordNoMatchWarning")));
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}