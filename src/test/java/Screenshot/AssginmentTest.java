package Screenshot;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssginmentTest {
	@Test
	public void webPageScreenshotTest() throws IOException, InterruptedException {
		//	Date d1 = new Date();
		//	String s=d1.toString().replace(':', '-');
		String d2= new Date().toString().replace(':', '-');
			
			WebDriver d= new ChromeDriver();
			d.manage().window().maximize();
			d.get("https://www.flipkart.com/");
			Thread.sleep(3000);
			WebElement s = d.findElement(By.name("q"));
			s.sendKeys("Vivo");
			s.sendKeys(Keys.ENTER);
			Thread.sleep(3000);
			WebElement t = d.findElement(By.xpath("//div[text()='vivo T3x 5G (Crimson Blss, 128 GB)']"));
			t.click();
			Thread.sleep(3000);
		//step 1: downcast
			TakesScreenshot ts = (TakesScreenshot) d;
			//step 2: store screenshot inside temp variable in the 
			File temp= ts.getScreenshotAs(OutputType.FILE);
			//step 3: create permanent location
			File destination = new File ("./Assignment/pic"+d2+".png");
			//step 4:created a folder & moved screenshot from temp to permanent location
			FileUtils.copyFile(temp, destination);
			//d.close();
	}
}
