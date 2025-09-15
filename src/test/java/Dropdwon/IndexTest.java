package Dropdwon;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class IndexTest {
	@Test
	public void dropDownTest() throws InterruptedException {
		WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://letcode.in/dropdowns");
		 
		  WebElement dropdown = d.findElement(By.id("fruits"));
		  Select s= new Select(dropdown);
		  
		  List<WebElement> allnames = s.getOptions();//return multiple element 
		  for(WebElement fruit:allnames) {
			  System.out.println(fruit.getText());
		  }
	}
		  
		  @Test
			public void dropDown1Test() throws InterruptedException {
				WebDriver d = new ChromeDriver();
				 d.manage().window().maximize();
				 d.get("https://letcode.in/dropdowns");
				 
				  WebElement dropdown = d.findElement(By.id("superheros"));
				  Select s= new Select(dropdown); 
				s.selectByVisibleText("Black Panther");
				s.selectByVisibleText("The Avengers");
				s.selectByVisibleText("Batman");
				
				  
				  List<WebElement> allnames = s.getAllSelectedOptions();//return multiple element 
				  for(WebElement fruit:allnames) {
					  System.out.println(fruit.getText());
				  }
	}
		  
		  @Test
			public void dropDown2Test() throws InterruptedException {
				WebDriver d = new ChromeDriver();
				 d.manage().window().maximize();
				 d.get("https://letcode.in/dropdowns");
				 
				  WebElement dropdown = d.findElement(By.id("superheros"));
				  Select s= new Select(dropdown); 
				s.selectByVisibleText("Black Panther");
				s.selectByVisibleText("The Avengers");
				s.selectByVisibleText("Batman");
				
				  
			     System.out.println(s.getFirstSelectedOption().getText()); 
			     s.deselectAll();
				 
	}
}
