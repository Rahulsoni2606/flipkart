package Dropdwon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class selectTest {
	@Test
	public void dropDownTest() throws InterruptedException {
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/dropdowns");
		WebElement s = d.findElement(By.id("superheros"));
		WebElement s1 = d.findElement(By.id("fruits"));
		Select s2 = new Select(s1);
		s2.selectByValue("1");
		s2 = new Select(s);
		s2.selectByVisibleText("Black Panther");
		Thread.sleep(4000);
		s2.deselectByIndex(1);
		
	}
}
