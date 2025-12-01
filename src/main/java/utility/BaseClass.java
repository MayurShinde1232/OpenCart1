package utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import utility.ExcelDataProvider;
import io.github.bonigarcia.wdm.WebDriverManager;
import pomPages.login;

public class BaseClass {
	
	public static ConfigDataProvider config;
	public static ExcelDataProvider data;
	public static WebDriver driver;

	@BeforeSuite
	public void initialization() throws Exception
	{
		config= new ConfigDataProvider();
		data= new ExcelDataProvider();
	}
	
	
	@BeforeMethod
	
	@Parameters("browserName")

	public void B_Open(String browserName)
	{
		if(browserName.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			 driver= new ChromeDriver();
			driver.get(config.getBaseUrl());
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			 driver= new EdgeDriver();
			driver.get(config.getBaseUrl());
		}
	}
	
	

}
