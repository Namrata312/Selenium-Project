package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");

		WebElement text = driver.findElement(By.id("userName"));

		Actions action = new Actions(driver);
		action.click(text);
		action .sendKeys("jkjs");
		action.keyDown(Keys.SHIFT);
		action.sendKeys("ajsm");
		action.keyUp(Keys.SHIFT);
	    action.perform();

	}

}
