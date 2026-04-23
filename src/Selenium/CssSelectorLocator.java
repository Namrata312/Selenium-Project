package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorLocator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://demoqa.com/text-box");

//1.tag and classname= (.)sign input.from-control

driver.findElement(By.cssSelector("input.form-control")).sendKeys("Namrata");


//2.tag and id=(#)sign   input#useremail
driver.findElement(By.cssSelector("input#userEmail")).sendKeys("abc@gmail.com");

//3. tag and atrributes=([])sign    textarea[placeholder="current Address"]
driver.findElement(By.cssSelector("textarea[placeholder=\"Current Address\"]")).sendKeys("Thane");

//4.tag,classname and atrributes=     textarea.from-control[id="permanantAddress"]
driver.findElement(By.cssSelector("textarea.form-control[id=\"permanentAddress\"]")).sendKeys("Thane");
driver.findElement(By.cssSelector("button#submit")).click();
	}

}
