package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.tutorialspoint.com/selenium/practice/radio-button.php");
driver.findElement(By.xpath("(//input[@value=\"igottwo\"])")).click();

	}

}
