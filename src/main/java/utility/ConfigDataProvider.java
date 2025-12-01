package utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigDataProvider {
	
	public static Properties pro;
	public  ConfigDataProvider() throws IOException
	{
		String reportPath="D:\\Automatio Testing\\iClient\\Config\\config.properties";
				//System.getProperty("user.dir")+"\\Config\\config.properties";
		FileInputStream file = new FileInputStream(reportPath);
		 pro= new Properties();
		pro.load(file);
		
	}
	
	
	public String getBaseUrl() {
		// TODO Auto-generated method stub
		return pro.getProperty("baseUrl");
	}

}
