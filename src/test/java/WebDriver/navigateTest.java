package WebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class navigateTest {
	@Test
	public void navigationTest()  {
		WebDriver d = new ChromeDriver();
	
		d.get("https://www.flipkart.com/");
		d.navigate().back();
		d.navigate().forward();
		d.navigate().refresh();
		d.navigate().to("https://www.google.com/");
	}
}
