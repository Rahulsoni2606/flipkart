package Screenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MayntraTest {
	 @Test
	 public void webElement() throws IOException {
		 WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://www.myntra.com/");
		 
		 TakesScreenshot t = (TakesScreenshot)d;
		 File temp = t.getScreenshotAs(OutputType.FILE);
		 File destination = new File("./Watchs/pic.png");
		 FileUtils.copyFile(temp, destination);
		 
		 
	 }
}
