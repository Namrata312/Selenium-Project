package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptScrollDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.amazon.in/");
JavascriptExecutor js=(JavascriptExecutor) driver;
js.executeScript("window.scrollBy(0,1000)");
driver.manage().window().maximize();
Thread.sleep(2000);
WebElement element=driver.findElement(By.xpath("//img[@alt=\"KLOSIA Women's Rayon Printed Anarkali Kurta and Pant with Dupatta Set\"]"));
js.executeScript("arguments[0].scrollIntoView();", element);
Thread.sleep(2000);
js.executeScript("window.scrollTo(0,document.body.scrollHeight");
Thread.sleep(2000);
js.executeScript("window.scrollBy(500,0)");
Thread.sleep(2000);
js.executeScript("window.scrollTo(document.body.scrollHeight,0)");









	}

}
