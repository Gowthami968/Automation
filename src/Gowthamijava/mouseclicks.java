package Gowthamijava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseclicks {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		WebElement right = driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		act.contextClick(right).perform();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[2]")).click();
		Thread.sleep(4000);
		
		driver.switchTo().alert().accept();
		driver.close();
	}

}
