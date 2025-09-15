package Data_driven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class dataDrivenTest {
	@Test
	public void commonTest() throws IOException {
		
	//step1:
	FileInputStream fis = new FileInputStream("src\\test\\resources\\data.properties");
	
	Properties p = new Properties();
	
	p.load(fis);
	
	//String Browser = p.getProperty("browser");
	String url = p.getProperty("url");
	String username = p.getProperty("username");
	String password = p.getProperty("password");
	
	WebDriver  driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get(url);
	driver.findElement(By.name("username")).sendKeys(username);
	driver.findElement(By.name("password")).sendKeys(password);
	
	}
	
}
