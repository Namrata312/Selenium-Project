package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameLocator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://demo.guru99.com/test/newtours/register.php");
driver.findElement(By.name("email")).sendKeys("abcd");
driver.findElement(By.name("password")).sendKeys("xyz");
driver.findElement(By.name("confirmPassword")).sendKeys("xyz");
driver.findElement(By.name("submit")).click();





	}

}
