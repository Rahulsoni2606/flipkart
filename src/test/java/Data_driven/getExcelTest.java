package Data_driven;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class getExcelTest {
	@Test
	public void ExcelTest() throws Exception, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Pc\\OneDrive\\Desktop\\EXCEL_SHEET.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
//		 Sheet sheet = wb.getSheet("Sheet1");
//		 Row row = sheet.getRow(1);
//		Cell cell = row.getCell(1);
//		String username = cell.getStringCellValue();
		//System.out.println(username);
		String username = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.get("https://www.instagram.com/");
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys("12345");
	}
	
	@Test
	public void demoWebShopTest() throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Pc\\OneDrive\\Desktop\\EXCEL_SHEET.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		String firstname =  wb.getSheet("Sheet2").getRow(0).getCell(1).getStringCellValue();
		String lastname = wb.getSheet("Sheet2").getRow(1).getCell(1).getStringCellValue();
		String email = wb.getSheet("Sheet2").getRow(2).getCell(1).getStringCellValue();
		String password = wb.getSheet("Sheet2").getRow(3).getCell(1).getStringCellValue();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.get("https://demowebshop.tricentis.com/register");
		driver.findElement(By.name("FirstName")).sendKeys(firstname);
		driver.findElement(By.id("LastName")).sendKeys(lastname);
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
		
	 WebElement screenshot = driver.findElement(By.xpath("//div[@class='center-2']"));
	
	 	File temp=	screenshot.getScreenshotAs(OutputType.FILE);
			
		File destination = new File("./Screenshot/pic.png");
		
		FileUtils.copyFile(temp, destination);
	
	
	}
	
}
