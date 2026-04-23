package Selenium;


import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v141.page.model.Screenshot;
import org.openqa.selenium.firefox.HasFullPageScreenshot;

public class AlertsEx {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://demoqa.com/alerts");

driver.findElement(By.id("alertButton")).click();
Thread.sleep(2000);
driver.switchTo().alert().accept();
Thread.sleep(2000);

driver.findElement(By.id("confirmButton")).click();
Thread.sleep(2000);
driver.switchTo().alert().dismiss();

driver.findElement(By.id("promtButton")).click();
Thread.sleep(2000);
driver.switchTo().alert().sendKeys("data");
Thread.sleep(2000);
driver.switchTo().alert().accept();


File scrfile =((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(scrfile, new File("path/to/screenshot.png"));


	}

}
