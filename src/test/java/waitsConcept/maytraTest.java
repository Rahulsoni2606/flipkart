package waitsConcept;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class maytraTest {
	@Test
	public void maytraAppTest() throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://www.myntra.com/");
		WebElement s = d.findElement(By.className("desktop-searchBar"));
		s.click();
		s.sendKeys("Watches");
		s.sendKeys(Keys.ENTER);
		
		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
		d.findElement(By.xpath("//label[text()='Men']")).click();
		
		WebElement element = d.findElement(By.xpath("//label[text()='Men']"));
		
		wait.until(ExpectedConditions.elementToBeSelected(element));

		
		
		//Thread.sleep(3000);
		
		d.findElement(By.xpath("//label[text()='Smart Watches']")).click();
		
		d.findElement(By.partialLinkText("Drift+ BT Calling Smart Watch")).click();
	}
} 
