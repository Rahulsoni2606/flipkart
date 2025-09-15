package Webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class getlocationTest {
	@Test
	public void getlocationsTest() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.pantaloons.com/");
		
		Point size = d.findElement(By.linkText("WOMEN")).getLocation();
			System.out.println(size.getX());
			System.out.println(size.getY());
			
		size=d.findElement(By.cssSelector("input[placeholder='Search']")).getLocation();
			System.out.println(size.getX());
			System.out.println(size.getY());
			
		Rectangle rec = d.findElement(By.cssSelector("img[alt=\"logoIcon\"]")).getRect();
		System.out.println(rec.getX()+" "+rec.getY()+" "+rec.height+" "+rec.width);
		
	}
}
