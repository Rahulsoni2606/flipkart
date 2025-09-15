package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class tiraTest {
	
	@Test
	public void tirePageTest() throws InterruptedException {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.tirabeauty.com/");
		WebElement search = d.findElement(By.id("search"));
		search.click();
		search.sendKeys("Perfume");
		search.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		d.findElement(By.cssSelector("img[src='https://cdn.tirabeauty.com/v2/billowing-snowflake-434234/tira-p/wrkr/products/pictures/item/free/original/1145136/S9kJ3aGat_-1145136_1.jpg']")).click();
		//System.out.println(d.getCurrentUrl());
		//d.close();
	}
	@Test
	public void tirePage2Test() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.tirabeauty.com/");
		WebElement search = d.findElement(By.id("search"));
		search.sendKeys("Facewash");
		//d.navigate().refresh();
		search.click();
		d.close();
		

	}
	@Test
	public void tirePage3Test() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.tirabeauty.com/");
		WebElement search = d.findElement(By.id("search"));
		search.click();
		search.sendKeys("Sunscreen");
		System.out.println(d.getTitle());
		d.close();
	}
	
	@Test
	public void tirePage4Test() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.tirabeauty.com/");
	//	WebElement search = d.findElement(By.id("search"));
	//	search.sendKeys("Serum");
	//	System.out.println(d.getTitle());
		
		d.findElement(By.linkText("Tools & Appliances")).click();
		
		//d.close();
	}
	
	@Test
	public void tirePage5Test() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.tirabeauty.com/");
		WebElement search = d.findElement(By.id("search"));
		search.sendKeys("shaving kit");
		System.out.println(d.getPageSource());
		d.close();
	}

}
