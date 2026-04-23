package Selenium;



import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.tutorialspoint.com/selenium/practice/radio-button.php");
WebElement radio=driver.findElement(By.className("form-check-label"));
radio.click();

boolean enable=radio.isEnabled();
System.out.println(enable);

boolean display=radio.isDisplayed();
System.out.println(display);

boolean select=radio.isSelected();
System.out.println(select);

String text=radio.getText();
System.out.println(text);

String tagname=radio.getTagName();
System.out.println(tagname);

String atrribute=radio.getAttribute("type");
System.out.println(atrribute);

Dimension dimension=radio.getSize();
System.out.println("Height:" + dimension.height + "Width: " + dimension.width);


	}

}
