package WebDriver;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ManageTest {
  
	@Test
	public void getSizeTest() {
		
		// object
		WebDriver d = new ChromeDriver();// runtime polymorphysim
		//method chaining 
		//d.manage().window().maximize();
		//d.manage().window().minimize();
	//	d.manage().window().fullscreen();
		Dimension a = d.manage().window().getSize();
		System.out.println(a.getHeight());
		System.out.println(a.getWidth());	
	}
	
	@Test 
	public void setSizeTest() {
		WebDriver d = new ChromeDriver();// runtime polymorphysim
		Dimension a = new Dimension(200, 1000);
		d.manage().window().setSize(a);
	}
	
	@Test
	public void getPositionTest() {
		WebDriver d = new ChromeDriver();
		Point p = d.manage().window().getPosition();
		System.out.println(p.getX());
		System.out.println(p.getY());
	}
	
	@Test
	public void setPositionTest() {
		WebDriver d = new ChromeDriver();
		Point p = new Point(800, 300);
		d.manage().window().setPosition(p);
	}
	
	@Test
	public void gePageSourceTest() {
		WebDriver d = new ChromeDriver();
		d.get("https://www.flipkart.com/");
		String source = d.getPageSource();
		System.out.println(source);
	}
	
}
