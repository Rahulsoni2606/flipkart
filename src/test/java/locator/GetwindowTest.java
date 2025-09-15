package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetwindowTest {
	
	@Test
	public void maytraAppTest() throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/");
		WebElement s = d.findElement(By.className("desktop-searchBar"));
		s.click();
		s.sendKeys("Watches");
		s.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		d.findElement(By.cssSelector("img[alt='Spiky Kids Pack Of 2 Dial & Straps Analogue Multi Function Watch Combo_EVA19_BlkPnk']")).click();
		System.out.println(d.getWindowHandle());
	}
	
	@Test
	public void maytraApp1Test() throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/");
		WebElement s = d.findElement(By.className("desktop-searchBar"));
		s.click();
		s.sendKeys("Watches");
		s.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		d.findElement(By.cssSelector("img[alt='Spiky Kids Pack Of 2 Dial & Straps Analogue Multi Function Watch Combo_EVA19_BlkPnk']")).click();
		System.out.println(d.getWindowHandles());
	}
	

}
