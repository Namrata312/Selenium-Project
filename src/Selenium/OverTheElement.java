package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OverTheElement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.amazon.in/");
Actions action=new Actions(driver);
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
WebElement over=driver.findElement(By.xpath("//a[@class=\"nav-a nav-a-2   nav-progressive-attribute\"]"));
action.moveToElement(over).perform();
Thread.sleep(2000);
driver.findElement(By.linkText("Your Orders")).click();
	}

}
