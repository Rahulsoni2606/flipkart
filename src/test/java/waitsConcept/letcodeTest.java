package waitsConcept;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class letcodeTest {

	@Test
	public void maytraAppTest() throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/");
		WebElement s = d.findElement(By.className("desktop-searchBar"));
		//s.click();
		

		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(s));
		
		s.sendKeys("Watches");
		
	}
	
	@Test
	public void SelectByvalue() throws InterruptedException {
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/test");
		 
		WebElement edittext = d.findElement(By.partialLinkText("Edit"));
		
		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(2));
		wait.until(ExpectedConditions.elementToBeClickable(edittext));
		
		edittext.click();
		d.findElement(By.id("fullName")).sendKeys("Pune");
		 
	}	
	
	
	@Test
	public void Selectvalue() throws InterruptedException {
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/test");
		WebElement text = d.findElement(By.xpath("//p[text()='Practice test automation!']"));
		WebElement edittext = d.findElement(By.partialLinkText("Edit"));
		
//		FluentWait wait = new FluentWait(d);
//		wait.pollingEvery(Duration.ofSeconds(2));
//		wait.withTimeout(Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeSelected(text));
		Thread.sleep(3000);
		text.click();
		Thread.sleep(3000);
		edittext.click();
		d.findElement(By.id("fullName")).sendKeys("Pune");
		 
	}
}
