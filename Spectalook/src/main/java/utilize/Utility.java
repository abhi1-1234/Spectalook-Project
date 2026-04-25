package utilize;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Utility {

	public void getDataFromExcelSheet(String Sheetname, int Row, int Cell) throws  IOException {
		
		String s = "src\\test\\resources\\property_Files\\Spectalook data.xlsx" ;
		
		FileInputStream f = new FileInputStream(s);
		
		Cell g = WorkbookFactory.create(f).getSheet(Sheetname).getRow(Row).getCell(Cell);
		
		try 
		{
			String h = g.getStringCellValue();
		}
		catch(Exception e) 
		{
			try 
			{
				double y = g.getNumericCellValue();
			}
			catch (Exception e1) 
			{
				try 
				{
					Date d	= g.getDateCellValue();
				}
				catch (Exception p) 
				{
				System.out.println("Cell is empty");
			    }
			}
		}
	}
	

	public static void TakeScreenshot(WebDriver driver, String TestID) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd_mm_yyyy HH-mm-ss");
		
		LocalDateTime l = LocalDateTime.now();
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File dest = new File("C:\\Users\\lenovo\\Music\\Screenshots\\" + TestID + " " +dtf.format(l)+ ".jpeg");
		
		org.openqa.selenium.io.FileHandler.copy(src, dest);
		
	}
	
	public static void back(WebDriver driver) {
		try 
		{
			driver.navigate().back();
		}
		catch (Exception e) {
			driver.navigate().forward();
		}
	}
	
}
