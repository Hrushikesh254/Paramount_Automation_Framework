package com.paramount.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;

	public HomePage(WebDriver driver) {
//		super();
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
//	objects
	@FindBy(xpath = "//span[text()='My Account']")
	private WebElement myAccountDropMenu;
	
	@FindBy(linkText = "Login")
	private WebElement loginOption;
	
	@FindBy(linkText = "Register")
	private WebElement registerOption;
	
//	Actions
	public void clickOnMyAccount()
	{
		myAccountDropMenu.click();
	}
	
	public void selectLoginOption()
	{
		loginOption.click();
	}
	
	public void selectRegisterOption()
	{
		registerOption.click();
	}
	
	
}
