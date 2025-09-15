package Webelement;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class getAttribute {

	@Test
	public void getAttributeTest() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize(); 
		d.get("https://www.pantaloons.com/");
	@SuppressWarnings("deprecation")
	String s = d.findElement(By.cssSelector("input[placeholder=\"Search\"]")).getAttribute("placeholder");
	System.out.println(s);
	d.close();
	}
	
	@Test
	public void getCssValueTest() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.pantaloons.com/");
	String s = d.findElement(By.cssSelector("input[placeholder=\"Search\"]")).getCssValue("background-attachment");
	System.out.println(s);
	//d.close();
	}
}
