package Webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class sendKeysTest {
	@Test
	public void sendKeyTest()  {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demo.vtiger.com/vtigercrm/");
		//d.findElement(By.name("login")).submit();
//	 WebElement button = d.findElement(By.xpath("//button[text()='Sign in']"));
		//button.click();
	// 	button.sendKeys(Keys.ENTER);
	 //	button.submit();
	 //	d.findElement(By.id("username")).sendKeys(Keys.TAB);
	  WebElement a = d.findElement(By.id("username"));
	  a.sendKeys(Keys.CONTROL+"A");
	  a.sendKeys(Keys.CONTROL+"C");
	 	d.findElement(By.id("password")).sendKeys(Keys.CONTROL+"V");
}
}
