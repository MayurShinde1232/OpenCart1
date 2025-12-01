package pomPages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class login {
	
	@FindBy(how=How.XPATH,using="//input[@name='email']")private WebElement email;
	@FindBy(how=How.XPATH,using="//input[@name='pass']")private WebElement pass;
	@FindBy(how=How.XPATH,using="//button[@name='login']")private WebElement loginButton;
	public WebElement getEmail() {
		return email;
	}
	
	public WebElement getPass() {
		return pass;
	}
	
	public WebElement getLoginButton() {
		return loginButton;
	}
	


}
