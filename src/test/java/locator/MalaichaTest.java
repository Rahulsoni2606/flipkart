package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MalaichaTest {
	@Test
	public void malaichaLoginTest() throws Exception {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://shop-global.malaicha.com/login");
		d.findElement(By.xpath("//button[text()='Register']")).click();
		Thread.sleep(2000);
		d.findElement(By.name("firstName")).sendKeys("Aashish");
		Thread.sleep(2000);
		d.findElement(By.name("lastName")).sendKeys("Prajapati");
		Thread.sleep(2000);
		d.findElement(By.name("email")).sendKeys("aasheeshk104@gmail.com");
		Thread.sleep(2000);
		d.findElement(By.name("mobileNumber")).sendKeys("9300335437");
		//Thread.sleep(2000);
		d.findElement(By.cssSelector("img[src='../assets/images/icons/globe.svg']")).click();
		Thread.sleep(2000);
		d.findElement(By.cssSelector("input[placeholder='Search..']")).sendKeys("india");
		Thread.sleep(2000);
		d.findElement(By.xpath("//li[@class='trans-all'][2]")).click();
		Thread.sleep(2000);
		d.findElement(By.name("password")).sendKeys("Ashish@123");
		d.findElement(By.name("confirmPassword")).sendKeys("Ashish@123");
		Thread.sleep(2000);
		d.findElement(By.xpath("//p[text()='By selecting submit, I accept Malaicha.com']")).click();
		d.findElement(By.xpath("//button[text()='Submit']")).click();
		
	}
}
