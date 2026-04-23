package Selenium;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFile {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/upload-download");
		Thread.sleep(2000);
		driver.findElement(By.id("uploadFile")).sendKeys("C:\\Users\\patil\\Downloads\\NAMRATAPATIL.docx");
		Thread.sleep(2000);

driver.findElement(By.id("downloadButton")).click();
Thread.sleep(2000);



	}
}
