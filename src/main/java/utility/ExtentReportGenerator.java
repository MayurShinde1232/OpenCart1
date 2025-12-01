package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportGenerator {
	
	public static ExtentReports extent;
	public static ExtentReports getReports()
	{
		String reportPath= System.getProperty("user.dir")+"\\Reports\\test.html";
		ExtentSparkReporter reporter= new ExtentSparkReporter(reportPath);
		reporter.config().setDocumentTitle("Automation Test Report");
		reporter.config().setReportName("Facbook Application");
		reporter.config().setTheme(Theme.DARK);
		
		extent= new ExtentReports();
		extent.attachReporter(reporter);
		
		extent.setSystemInfo("Module Name", "LoginPage");
		extent.setSystemInfo("O.S", "Windows 11");
		extent.setSystemInfo("QA", "Mayur Shinde");
		return extent;
	}

}
