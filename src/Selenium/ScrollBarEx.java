package Selenium;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollBarEx {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.flipkart.com/");
Actions action=new Actions(driver);

action.keyDown(Keys.PAGE_DOWN).perform();
Thread.sleep(2000);
action.keyDown(Keys.PAGE_DOWN).perform();
Thread.sleep(2000);
action.keyDown(Keys.PAGE_UP).perform();
Thread.sleep(2000);
action.keyDown(Keys.END).perform();
Thread.sleep(2000);
action.keyDown(Keys.HOME).perform();
Thread.sleep(2000);

	}

}
