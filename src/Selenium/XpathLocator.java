package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLocator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://demo.automationtesting.in/Register.html");
driver.findElement(By.xpath("(//input[@placeholder=\"First Name\"])")).sendKeys("Namrata");
driver.findElement(By.xpath("(//input[@placeholder=\"Last Name\"])")).sendKeys("Patil");
driver.findElement(By.xpath("(//textarea[@rows=\"3\"])")).sendKeys("Thane");
driver.findElement(By.xpath("(//input[@type=\"email\"])")).sendKeys("abc@gmail.com");
	}

}
