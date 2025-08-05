package Gowthamiselenniumworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;

public class Login1 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new EdgeDriver();
	driver.get("https://demo.guru99.com/V4/");
	driver.manage().window().maximize();
	driver.findElement(By.name("uid")).sendKeys("mngr627326");
	Thread.sleep(3000);
	driver.findElement(By.name("password")).sendKeys("AmYzazY");
	driver.findElement(By.name("btnLogin")).click();
	
	}

}
