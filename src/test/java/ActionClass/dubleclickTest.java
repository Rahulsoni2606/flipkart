package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class dubleclickTest {
	@Test
	public void scrollActionTest() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		// d.get("https://www.pantaloons.com/");
		 d.get("https://letcode.in/test");
		 Actions a = new Actions(d);
		 a.scrollByAmount(0, 1000).perform();
		 Thread.sleep(4000);
		 a.scrollByAmount(0, -300).perform();
	}
	
	@Test
	public void scrollingActionTest() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		// d.get("https://www.pantaloons.com/");
		 d.get("https://letcode.in/test");
		 Thread.sleep(4000);
		 
		WebElement text = d.findElement(By.xpath("//p[text()=' Be a multi-tasker ']"));
		
		Actions a = new Actions(d);
		 
		 //Thread.sleep(4000);
		 a.scrollToElement(text).perform();
		 text.click();
	}
}
