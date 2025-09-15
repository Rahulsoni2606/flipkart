package Webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IsenableTest {
	@Test
	public void maytraApp1Test() {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/");
		boolean s = d.findElement(By.className("desktop-searchBar")).isEnabled();
		System.out.println(s);
		d.close();
	}
	
	@Test
	public void Isenable1Test() {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("file:///C:/Users/Pc/OneDrive/Desktop/java/html2.html");
		boolean s = d.findElement(By.cssSelector("input[value=\"A\"")).isEnabled();
		System.out.println(s);
		//sd.close();
	}
	
	@Test
	public void CheckBoxTest() throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("file:///C:/Users/Pc/OneDrive/Desktop/java/html2.html");
		boolean s = d.findElement(By.cssSelector("input[type='checkbox']")).isSelected();
		System.out.println(s);
		//sd.close();
	}
	
	
	@Test
	public void selectedTest()  {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.orangehrm.com/");
		boolean s = d.findElement(By.xpath("//button[text()='Contact Sales']")).isDisplayed();
		System.out.println(s);
		//sd.close();
	}
	
	
	@Test
	public void selected1Test()  {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.actitime.com/free-online-trial");
		boolean s = d.findElement(By.id("confirm-button")).isEnabled();
		System.out.println(s);
		//sd.close();
		
	//wrong output because the isenable method work properly only input or button tagname
	}
	
	
}
