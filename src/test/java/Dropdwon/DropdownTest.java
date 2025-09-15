package Dropdwon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class DropdownTest {
	@Test
	public void isSelectTest() {
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/dropdowns");
		WebElement s = d.findElement(By.id("superheros"));
		
		Select se = new Select(s);
		System.out.println(se.isMultiple());
	}
	
	@Test
	public void SelectByIndexTest() {
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/dropdowns");
		WebElement s = d.findElement(By.id("superheros"));
		
		Select se = new Select(s);
		se.selectByIndex(5);
	}
	
	@Test
	 public void SelectElementTest() {
		 WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement s = d.findElement(By.id("month"));
		 
		Select se = new Select(s);
		se.selectByIndex(3);
	 }
	
	@Test
	 public void SelectByVisibleTest() {
		 WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://www.facebook.com/r.php?entry_point=login");
		 //identify webelement
		WebElement s = d.findElement(By.id("month"));
		 //create object of select class
		Select se = new Select(s);
		//call non-static mothods
		se.selectByVisibleText("Jan");
		
	 }
	
	@Test
	 public void SelectByValueTest() {
		 WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement s = d.findElement(By.id("month"));
		 
		Select se = new Select(s);
		se.selectByValue("3");
	 }
	
	@Test
	public void SelectByvalue() throws InterruptedException {
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/dropdowns");
		WebElement s = d.findElement(By.id("superheros"));
		
		Select se = new Select(s);
		se.selectByValue("bt");
		se.selectByValue("aq");
		Thread.sleep(3000);
		se.deselectByVisibleText("Aquaman");
	}
}
