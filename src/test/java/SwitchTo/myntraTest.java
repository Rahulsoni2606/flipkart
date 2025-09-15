package SwitchTo;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class myntraTest {
	@Test
	public void maytraAppTest() throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		
		d.get("https://www.myntra.com/");
		WebElement s = d.findElement(By.className("desktop-searchBar"));
		
		s.sendKeys("Watches");
		s.sendKeys(Keys.ENTER);
		d.findElement(By.xpath("//img[@alt=\"Fastrack Men Dial & Bracelet Style Straps Analogue Watch\"]")).click();
		String perentwindow = d.getWindowHandle(); 
		Set<String> win = d.getWindowHandles();
		
		for (String id : win) {
			d.switchTo().window(id);
		}
		
		d.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
		
		d.switchTo().window(perentwindow);
		
		d.findElement(By.xpath("//img[@title='Carlton London Women Dial & Stainless Steel Bracelet Style Straps Analogue Watch CLSSCDGRN']")).click();
	
	}
}
