package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ImplicitWaitEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
driver.findElement(By.id("btn1")).click();
driver.findElement(By.id("txt1")).sendKeys("abc");

driver.findElement(By.id("btn2")).click();
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(11));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("xyz")));
driver.findElement(By.id("txt2")).sendKeys("text2");
	}

}
