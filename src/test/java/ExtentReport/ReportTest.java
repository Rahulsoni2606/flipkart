package ExtentReport;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ReportTest {
	
	ExtentReports rsp;
	
	@BeforeSuite
	public void BS() {
		ExtentSparkReporter esp = new ExtentSparkReporter("./Report/file.png");
		esp.config().setReportName("Amazon");
		esp.config().setTheme(Theme.DARK);
		esp.config().setDocumentTitle("Report for Amazon");
		
		rsp = new ExtentReports();
		rsp.attachReporter(esp);
		rsp.setSystemInfo("Browser", "Chrome");
		rsp.setSystemInfo("OS", "Windows");
		rsp.setSystemInfo("Author", "Aashish");
	}
	
	
	@Test
	public void freshTest() throws Exception {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		d.findElement(By.partialLinkText("White Sofa")).click();
		
		ExtentTest test = rsp.createTest("Filpkart");
		test.log(Status.INFO, "Home Page Displayed");
		
		TakesScreenshot ts = (TakesScreenshot) d;
		String temp = ts.getScreenshotAs(OutputType.BASE64);
		
		if(d.getTitle().contains("Pune")) {
			test.log(Status.PASS, "Title contais Pune");
		} else {
			test.log(Status.FAIL, "Title not contains Pune");
			test.addScreenCaptureFromBase64String(temp);
		}
		
		d.quit();
		
	}
	
	@Test
	public void maytraAppTest() throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		d.get("https://www.myntra.com/");
		WebElement s = d.findElement(By.className("desktop-searchBar"));
		s.click();
		s.sendKeys("Watches");
		s.sendKeys(Keys.ENTER);
		
		ExtentTest test = rsp.createTest("Mytra");
		test.log(Status.INFO, "Home Page Displayed");
		
		TakesScreenshot ts = (TakesScreenshot) d;
		String temp = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(temp);
		
		d.quit();
		
	}
	
	@AfterSuite
	public void As() {
		rsp.flush();
	}
}
