package Gowthamijava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick {

	public static void main(String[] args) throws InterruptedException {
	  WebDriver driver = new EdgeDriver();
	  driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	  driver.manage().window().maximize();
	  
	   WebElement dclick = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
	  Actions act = new Actions(driver);
	  act.doubleClick(dclick).perform();
	  Thread.sleep(3000);
	  
	 driver.switchTo().alert().accept();
	 driver.close();
	 
	  
	}

}
