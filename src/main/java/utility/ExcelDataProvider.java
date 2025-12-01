package utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvider {
	private String loginId;
    private String password;
	public ExcelDataProvider() throws IOException
	{
		String sheetPath= System.getProperty("user.dir")+"\\TestData\\LoginData.xlsx";
		FileInputStream file= new FileInputStream(sheetPath);
		XSSFWorkbook xs= new XSSFWorkbook(file);
		 loginId= xs.getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
		 password=xs.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
	}
	
	 public String getLoginId() {
	        return loginId;
	    }
	 public String getPassword() {
	        return password;
	    }
	
	
	
	

}
