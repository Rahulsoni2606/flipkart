package Basic;

import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendsReportTest {
	@Test
	public void reportTest()  {
		String dateTime = new Date().toString().replace(':', '-');
		
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/test");
		 
		 ExtentSparkReporter esp = new ExtentSparkReporter("./Report/letcode1"+dateTime+".png");//to configure
		 esp.config().setReportName("Ashish");//set report name
		 esp.config().setTheme(Theme.DARK);//set theme
		 esp.config().setDocumentTitle("Prajapati");//set title for the report 
		 
		 
		 ExtentReports rep = new ExtentReports(); //generate the report
		 rep.attachReporter(esp);
		 rep.setSystemInfo("Browser", "Chrome");
		 rep.setSystemInfo("OS", "Windows");
		 rep.setSystemInfo("Author", "Pune");
		 rep.flush(); // to back up
		 
		 
		 
	}
}
