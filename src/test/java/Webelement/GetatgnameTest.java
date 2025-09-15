package Webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetatgnameTest {
	@Test
	public void gettagnameText() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.pantaloons.com/");
		//indentify searchtf  & enter bag
		d.findElement(By.cssSelector("input[placeholder='Search']")).sendKeys("Bags");
		//click on search icon
		d.findElement(By.cssSelector("span[class=\"desktopHomePageSprite HeaderSearch\"]")).click();
		String s = d.findElement(By.linkText("WOMEN")).getTagName();
		System.out.println(s);
		
		 Dimension size = d.findElement(By.linkText("WOMEN")).getSize();
		System.out.println(size);
		
		size=d.findElement(By.cssSelector("input[placeholder='Search']")).getSize();
		System.out.println(size);
		
	}
}
