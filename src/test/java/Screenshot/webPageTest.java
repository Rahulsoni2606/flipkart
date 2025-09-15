package Screenshot;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class webPageTest {
	@Test
	public void webPageScreenshotTest() throws IOException, InterruptedException {
	//	Date d1 = new Date();
	//	String s=d1.toString().replace(':', '-');
		String d2= new Date().toString().replace(':', '-');
		
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
		Thread.sleep(3000);
		WebElement search = d.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("Watches"); 
		search.sendKeys(Keys.ENTER);
		WebElement s = d.findElement(By.cssSelector("img[alt='Sponsored Ad - Fastrack Discovery Smart Watch, 4.9 CM AMOLED Display, SingleSync BT Calling, Built-in GPS, 100+ Multispor...']"));
	
		//step 1: downcast
//	  TakesScreenshot ts = (TakesScreenshot) d;
		//step 2: store screenshot inside temp variable in the 
		File temp= s.getScreenshotAs(OutputType.FILE);
	
		//step 3: create permanent location
		File destination = new File ("Selenium/Pune/pic"+d2+".png");
		//step 4:created a folder & moved screenshot from temp to permanent location
		FileUtils.copyFile(temp, destination);
		
	//	d.close();
	}
}
