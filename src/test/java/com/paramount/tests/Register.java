package com.paramount.tests;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.paramount.base.Base;
import com.paramount.pages.HomePage;
import com.paramount.pages.RegisterPage;

public class Register extends Base {

	WebDriver driver;
	RegisterPage registerPage;

	@BeforeMethod
	public void setup() throws IOException {

		loadPropertiesFile();

		driver = initializeBrowserAndOpenApplication(
				prop.getProperty("browserName"),
				prop.getProperty("url"));

		HomePage homePage = new HomePage(driver);
		homePage.clickOnMyAccount();
		homePage.selectRegisterOption();

		registerPage = new RegisterPage(driver);
	}

	@Test(priority = 1)
	public void verifyRegisteringAccountWithMandatoryFields() {

		String email = "rushikesh" + System.currentTimeMillis() + "@gmail.com";

		registerPage.registerWithMandatoryFields(
				"Rushikesh",
				"Wagh",
				email,
				"1234567890",
				"Rushi@123");

		String actualHeading = driver.findElement(
				org.openqa.selenium.By.xpath("//div[@id='content']/h1"))
				.getText();

		Assert.assertEquals(actualHeading,
				"Your Account Has Been Created!");
	}

	@Test(priority = 2)
	public void verifyRegisteringAccountWithAllFields() {

		String email = "rushikesh" + System.currentTimeMillis() + "@gmail.com";

		registerPage.registerWithAllFields(
				"Rushikesh",
				"Wagh",
				email,
				"1234567890",
				"Rushi@123");

		String actualHeading = driver.findElement(
				org.openqa.selenium.By.xpath("//div[@id='content']/h1"))
				.getText();

		Assert.assertEquals(actualHeading,
				"Your Account Has Been Created!");
	}

	@Test(priority = 3)
	public void verifyRegisteringAccountWithDuplicateEmail() {

		registerPage.registerWithMandatoryFields(
				"Rushikesh",
				"Wagh",
				"rashmisathe@gmail.com",
				"1234567890",
				"Rushi@123");

		String actualWarning =
				registerPage.retrieveDuplicateEmailAddressWarning();

		Assert.assertTrue(actualWarning.contains(
				"Warning: E-Mail Address is already registered!"));
	}

	@Test(priority = 4)
	public void verifyRegisterWithoutMandatoryFields() {

		registerPage.clickOnContinueButton();

		Assert.assertTrue(

				registerPage.displayStatusOfWarningMessages(

						"Warning: You must agree to the Privacy Policy!",
						"First Name must be between 1 and 32 characters!",
						"Last Name must be between 1 and 32 characters!",
						"E-Mail Address does not appear to be valid!",
						"Telephone must be between 3 and 32 characters!",
						"Password must be between 4 and 20 characters!")

		);
	}

	@Test(priority = 5)
	public void verifyRegisterWithPasswordMismatch() {

		String email = "rushikesh" + System.currentTimeMillis() + "@gmail.com";

		registerPage.enterFirstName("Rushikesh");
		registerPage.enterLastName("Wagh");
		registerPage.enterEmailAddress(email);
		registerPage.enterTelephoneNumber("1234567890");
		registerPage.enterPassword("Rushi@123");
		registerPage.enterConfirmPassword("Rushi@456");
		registerPage.selectPrivacyPolicy();
		registerPage.clickOnContinueButton();

//		String actualWarning =
//				registerPage.retrievePasswordWarning();
		
		String actualWarning =
		        registerPage.retrievePasswordMismatchWarning();

		Assert.assertEquals(actualWarning,
				"Password confirmation does not match password!");
	}

	@AfterMethod
	public void tearDown() {

		driver.quit();
	}
}