package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://demoqa.com/date-picker");
Actions action=new Actions(driver);

action.keyDown(Keys.PAGE_DOWN).perform();
Thread.sleep(2000);

WebElement date=driver.findElement(By.id("datePickerMonthYearInput"));
date.click();

Select year=new Select (driver.findElement(By.className("react-datepicker__year-select")));
year.selectByContainsVisibleText("2023");
Thread.sleep(2000);
Select month=new Select(driver.findElement(By.className("react-datepicker__month-select")));
month.selectByContainsVisibleText("September");
Thread.sleep(2000);
driver.findElement(By.xpath("//div[@aria-label=\\\"Choose Thursday, September 28th, 2023\\\"]")).click();
	}

}
