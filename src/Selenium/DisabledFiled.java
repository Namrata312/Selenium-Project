package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DisabledFiled {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://proposalfinder.com/create-wedding-profile");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

driver.findElement(By.xpath("//input[@value=\"Edit\"][1]")).click();

driver.findElement(By.id("cp-fname")).sendKeys("abc");

driver.findElement(By.id("cp-mname")).sendKeys("xyz");

driver.findElement(By.id("cp-lname")).sendKeys("pqr");

	
JavascriptExecutor js=(JavascriptExecutor)driver;

WebElement gender = driver.findElement(By.id("cp-gender"));

js.executeScript("arguments[0].removeAttribute('disabled')", gender);

Select S1=new Select(gender);
S1.selectByContainsVisibleText("Female");



WebElement religion=driver.findElement(By.id("cp-religion"));
js.executeScript("arguments[0].removeAttribute('disabled')", religion);

Select S2=new Select(religion);
S2.selectByContainsVisibleText("Hindu");



WebElement status=driver.findElement(By.id("cp-mstatus"));

Select S3=new Select(status);
S2.selectByContainsVisibleText("Unmarried");


WebElement living=driver.findElement(By.xpath("//select[@id=\"cp-gender\"]"));
js.executeScript("arguments[0].removeAttribute('disabled')", living);

Select S4=new Select(living);
S4.selectByContainsVisibleText("Yes");


WebElement GraduationType=driver.findElement(By.id("cp-gtype"));
js.executeScript("arguments[0].removeAttribute('disabled')", GraduationType);

Select S5=new Select(GraduationType);
S5.selectByContainsVisibleText("Graduated");









	}

}
