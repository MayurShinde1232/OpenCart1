package Utility;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

   public static  ConfigDataProvider config;



    @BeforeMethod
        public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        String url= config.getBaseUrl("BaseUrl");
        driver.get(url);
        //driver.get("https://www.opencart.com/index.php?route=cms/demo");
        driver.manage().window().maximize();
        }

}
