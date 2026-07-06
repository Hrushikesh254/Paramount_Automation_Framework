package com.paramount.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {

	public WebDriver driver;
	public Properties prop;
	public void loadPropertiesFile() throws IOException
	{
		prop = new Properties();
		File propFile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties");
		FileInputStream fis = new FileInputStream(propFile);
		prop.load(fis);
	}
	public WebDriver initializeBrowserAndOpenApplication(String browserName, String url)
	{

	    if(browserName.equals("Chrome"))
	    {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	    }
	    else if(browserName.equals("Edge"))
	    {
	        WebDriverManager.edgedriver().setup();
	        driver = new EdgeDriver();
	    }
	    else if(browserName.equals("FireFox"))
	    {
	        WebDriverManager.firefoxdriver().setup();
	        driver = new FirefoxDriver();
	    }

	    // ✅ Ye lines if-else ke baad rahengi
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get(url);
	    driver.manage().window().maximize();

	    return driver;
	}
}
