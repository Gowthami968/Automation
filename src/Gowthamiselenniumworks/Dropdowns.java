package Gowthamiselenniumworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new EdgeDriver();
	driver.get("https://demo.guru99.com/insurance/v1/register.php");
	
	Select dropdown = new Select(driver.findElement(By.name("title")));
	dropdown.selectByIndex(4);
	
	driver.findElement(By.id("user_firstname")).sendKeys("Vijay");
	driver.findElement(By.id("user_surname")).sendKeys("Noori");
	driver.findElement(By.id("user_phone")).sendKeys("9995555678");
	
	Select dropdown1 = new Select(driver.findElement(By.name("year")));
	dropdown1.selectByIndex(15);
	
	Select dropdown2 = new Select(driver.findElement(By.name("month")));
	dropdown2.selectByIndex(8);
	
	Select dropdown3 = new Select(driver.findElement(By.name("date")));
	dropdown3.selectByIndex(23);
	
	WebElement radio1 = driver.findElement(By.id("licencetype_f"));
	radio1.click();
	
	Select dropdown4 = new Select(driver.findElement(By.id("user_licenceperiod")));
	dropdown4.selectByValue("7");
	
	Select dropdown5 = new Select(driver.findElement(By.name("occupation")));
	dropdown5.selectByValue("4");
	
	driver.findElement(By.id("user_address_attributes_street")).sendKeys("Sai Nagar Street");
	driver.findElement(By.id("user_address_attributes_city")).sendKeys("Hyderabad");
	driver.findElement(By.id("user_address_attributes_county")).sendKeys("India");
	driver.findElement(By.id("user_address_attributes_postcode")).sendKeys("500074");
	driver.findElement(By.id("user_user_detail_attributes_email")).sendKeys("noorivijay@gmail.com");
	driver.findElement(By.id("user_user_detail_attributes_password")).sendKeys("12345678");
	driver.findElement(By.id("user_user_detail_attributes_password_confirmation")).sendKeys("12345678");
	
	driver.findElement(By.name("submit")).click();
	
	
	}

}
