package WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoQspiderTest {
	@Test 
	public void launchTest() throws InterruptedException {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/");
		d.findElement(By.cssSelector("p[class='text-[#000000] text-[0.75rem] mt-2']")).click();
		Thread.sleep(3000);
		//WebElement s = d.findElement(By.cssSelector("input[placeholder='Enter your name']"));
		WebElement s = d.findElement(By.name("name"));
		s.sendKeys("Aashish Prajapati");
		d.findElement(By.id("email")).sendKeys("aasheeshprajapati9300@gmail.com");
		d.findElement(By.id("password")).sendKeys("Aashish@123");
		d.findElement(By.xpath("//*[@id=\"demoUI\"]/main/section/article[1]/aside/article/aside[2]/div/div/form/div[4]/button")).click();
		
		
}
}
