package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextLoctor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.facebook.com/login.php/");
driver.findElement(By.linkText("Forgotten account?")).click();
driver.findElement(By.partialLinkText("account")).click();
	}

}
