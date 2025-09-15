package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class googleTest {
		@Test
		public void googlePageTest() {
			
			WebDriver d = new ChromeDriver();// launch empty chrome browser
			// to maximize the window
			d.manage().window().maximize();
			d.get("https://www.google.com/");// launch application
			//d.findElement(null);// Step 1:of find  the element on webpage 
		//	d.findElement(By.id("APjFqb"));//Step 2:identify search text feild on webpage
		//	d.findElement(By.id("APjFqb")).click();//Step 3:identify search text feild on webpage & perfrom click operation
			d.findElement(By.id("APjFqb")).sendKeys("Pune");//Step 4: to perform type operation 
			d.findElement(By.id("APjFqb")).clear();//step 5: to clear search text feild
		}
		
		@Test
		public void GoogleTest() {
			WebDriver d = new ChromeDriver();
			d.manage().window().maximize();
			d.get("https://www.google.com/");
			WebElement searchtf = d.findElement(By.id("APjFqb"));//identify search text feild onces
			searchtf.click();// to click search text feild
			searchtf.sendKeys("Pune");// to type on text feild 
		//	searchtf.clear();// to clear text feild
			
		}
		
		@Test
		public void tirapageTest() {
			WebDriver d = new ChromeDriver();
			d.manage().window().maximize();
			d.get("https://www.google.com/");
			d.findElement(By.linkText("About")).click();	
		}
}
