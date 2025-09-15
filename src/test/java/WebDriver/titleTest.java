package WebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class titleTest {

	@Test
	public void loginPageTest() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.get("https://www.flipkart.com/");
		System.out.println(driver.getTitle());// get current webpage title
		driver.close();// To close the only one tab
	}
	@Test 
	public void launchAmazonTest() {
		WebDriver driver = new ChromeDriver();
	
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=14999957971022821945&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007788&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		System.out.println(driver.getCurrentUrl()); // get current webpage url
	//	driver.quit();// to close the all tabs
	//	driver.manage().window().maximize();//to maximize
	//	driver.manage().window().fullscreen();// to full screen the window
		System.out.println(driver.manage().window().getSize());
	}
}
