package css_xpath_selectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Combinations_Tag_ID_Attributes {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://qa-automation-practice.netlify.app/register");
		Thread.sleep(2000);
		//Tag+ID
//		<input type="text" class="form-control" id="firstName" placeholder="Enter first name">
		driver.findElement(By.cssSelector("input#firstName")).sendKeys("Blessie");
		Thread.sleep(2000);
		//Multiple Attributes
//		<input type="text" class="form-control" id="lastName" placeholder="Enter last name">
		driver.findElement(By.cssSelector("input[placeholder='Enter last name'][type='text']")).sendKeys("John");
		Thread.sleep(2000);
		//Tag+ID+Class
//		<input type="tel" class="form-control" id="phone" placeholder="Enter phone number">
		driver.findElement(By.cssSelector("input#phone.form-control")).sendKeys("9876543210");
		Thread.sleep(2000);
		driver.quit();
	}
}
