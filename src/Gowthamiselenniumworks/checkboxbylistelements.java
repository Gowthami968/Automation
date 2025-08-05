package Gowthamiselenniumworks;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.edge.EdgeDriver;

public class checkboxbylistelements {

	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		
		List<WebElement>
		chb = driver.findElements(By.xpath("//*[@type=\"checkbox\"]"));
		System.out.println(chb.size());
		
		for(int i=0; i<chb.size(); i++) {
			chb.get(i).click();
			
		}
		
	}//*[@type=\"checkbox\"]

}
