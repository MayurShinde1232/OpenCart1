package TestCases;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import pomPages.login;
import utility.BaseClass;

public class LoginPom extends BaseClass {
	
	@Test
	public void Method1()
	{
		login lgn= PageFactory.initElements(driver, login.class);
		lgn.getEmail().sendKeys(data.getLoginId());
		lgn.getPass().sendKeys(data.getPassword());
		lgn.getLoginButton().click();
		
	}

}
