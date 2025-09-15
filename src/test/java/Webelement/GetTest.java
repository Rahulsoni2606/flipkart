package Webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetTest {
	@Test
	public void sendKeyTest() throws Exception  {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
	String	s=d.findElement(By.xpath("//p[text()='Forgot Your Password? ']")).getText();
		System.out.println(s);
		s=d.findElement(By.linkText("OrangeHRM, Inc")).getText();
		System.out.println(s);
		s=d.findElement(By.name("password")).getText();
		System.out.println(s);
		
	}
}
