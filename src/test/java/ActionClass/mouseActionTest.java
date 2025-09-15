package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class mouseActionTest {
	@Test
	public void clickActionTest() {
		
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/test");
		 
		 WebElement S = d.findElement(By.partialLinkText("Drop-Down"));
		 // Create object of action class & pass driver reference in action constructor
		 Actions a = new Actions(d);
		 // call non static method
		 //a.click();//click on webpage 
		 a.click(S);//clicking on targeted on element (drop-down)
		 //call perfrom method
		 a.perform();
		 
	
	}
	
	@Test
	public void SendKeysActionTest() {
		
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/test");
		 
		 WebElement S = d.findElement(By.partialLinkText("Drop-Down"));
		 // Create object of action class & pass driver reference in action constructor
		 Actions a = new Actions(d);
		 // call non static method
		// a.sendKeys(Keys.PAGE_DOWN);//scrolling
		  a.sendKeys(S, Keys.ENTER).perform();
		 WebElement text = d.findElement(By.id("fullName"));
		// a.click(S);//clicking on targeted on element (drop-down)
		 //call perfrom method
		a.sendKeys(text, "Pune").perform();
		 
	}
	

	@Test
	public void contextclickTest() {
		
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/test");
		WebElement pom = d.findElement(By.partialLinkText("Page Object Model"));
		Actions a = new Actions(d);
		a.contextClick(pom);//right click on webelement
		a.perform();
	
	}
	
	@Test
	public void dragdropTest() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/droppable");
		WebElement drag = d.findElement(By.id("draggable"));
		WebElement drop = d.findElement(By.id("droppable"));
		Actions a = new Actions(d);
		Thread.sleep(4000);
		a.dragAndDrop(drag, drop).perform();
		a.clickAndHold(drag).moveToElement(drop).release(drop).perform();
	
	}
	
	
	@Test
	public void moveToElementTest() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/droppable");
		WebElement drag = d.findElement(By.id("draggable"));
		WebElement drop = d.findElement(By.id("droppable"));
		Actions a = new Actions(d);
		Thread.sleep(4000);
		a.dragAndDrop(drag, drop).perform();
		a.clickAndHold(drag).moveToElement(drop).release(drop).perform();
	
	}
	
}
