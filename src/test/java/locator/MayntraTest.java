package locator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MayntraTest {
	@Test
	public void maytraAppTest() throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement s = d.findElement(By.className("desktop-searchBar"));
		s.click();
		s.sendKeys("Watches");
		s.sendKeys(Keys.ENTER);
		
		d.findElement(By.xpath("//label[text()='Men']")).click();
		d.findElement(By.xpath("//label[text()='Smart Watches']")).click();
		d.findElement(By.cssSelector("img[src='https://assets.myntassets.com/dpr_2,q_60,w_210,c_limit,fl_progressive/assets/images/32531370/2025/3/25/c0ad37b6-d548-4812-ae13-ba9ccb3bdcdf1742879635628-Dire-138-25D-Curved-Display-Working-Crown-250-Watchfaces-Hea-1.jpg']")).click();
	
	
	}

}
