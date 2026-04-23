package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://demoqa.com/select-menu");
Select color=new Select(driver.findElement(By.id("oldSelectMenu")));
color.selectByContainsVisibleText("Purple");
Thread.sleep(2000);
color.selectByValue("7");
Thread.sleep(2000);
color.selectByIndex(10);


Select cars=new Select(driver.findElement(By.id("cars")));
cars.selectByContainsVisibleText("Audi");
Thread.sleep(2000);
cars.selectByIndex(2);	
Thread.sleep(2000);
cars.selectByValue("saab");

cars.deSelectByContainsVisibleText("Audi");
Thread.sleep(2000);
cars.deselectAll();


}

}
