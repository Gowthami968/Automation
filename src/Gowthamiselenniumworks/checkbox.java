package Gowthamiselenniumworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class checkbox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
        
		WebElement checkbox1=driver.findElement(By.id("vfb-6-0"));
		checkbox1.click();
		Thread.sleep(3000);
		
		WebElement checkbox2=driver.findElement(By.id("vfb-6-1"));
		checkbox2.click();
		Thread.sleep(3000);
		
		WebElement checkbox3=driver.findElement(By.id("vfb-6-2"));
		checkbox3.click();
	}

}
