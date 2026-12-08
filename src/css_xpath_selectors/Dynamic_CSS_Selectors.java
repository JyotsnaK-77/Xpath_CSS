package css_xpath_selectors;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dynamic_CSS_Selectors {

	public static void main(String[] args) throws Throwable {
		//Starts With ^=
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://qa-automation-practice.netlify.app/register");
		Thread.sleep(2000);
		 // Locate all input elements whose placeholder starts with 'Enter'
		List<WebElement> fields = driver.findElements(By.cssSelector("input[placeholder^='Enter']"));
		// Enter First Name using index 0
		fields.get(0).sendKeys("Blessie");
		Thread.sleep(2000);
		 // Enter Last Name using index 1
		fields.get(1).sendKeys("John");
		Thread.sleep(2000);
		 // Enter Phone Number using index 2
		fields.get(2).sendKeys("0123456789");
		Thread.sleep(2000);
		// Locate Country drop down using class attribute starting with 'browser-default'
		Select country = new Select(driver.findElement(By.cssSelector("select[class^='browser-default']")));
		 // Select country using index 7 (eighth option)
		country.selectByIndex(7);
		Thread.sleep(2000);
		// Enter Email using index 3
		fields.get(3).sendKeys("Joy@gmail.com");
		Thread.sleep(2000);
		// Locate Password using placeholder starting with 'Password'
		driver.findElement(By.cssSelector("input[placeholder^='Password']")).sendKeys("Joy");
		Thread.sleep(2000);
		// Close the browser
		driver.quit();
//		//Ends With $=
//		WebDriver driver = new ChromeDriver();
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.navigate().to("https://qa-automation-practice.netlify.app/register");
//		Thread.sleep(2000);
//		//Locate all input elements whose placeholder ends with 'name'
//		List<WebElement> fields = driver.findElements(By.cssSelector("input[placeholder$='name']"));
//		// Enter First Name using index 0
//		fields.get(0).sendKeys("Blessie");
//		Thread.sleep(2000);
//		 // Enter Last Name using index 1
//		fields.get(1).sendKeys("John");
//		Thread.sleep(2000);
//		 // Locate Phone Number using placeholder ending with 'number'
//		driver.findElement(By.cssSelector("input[placeholder$='number']")).sendKeys("9876543210");
//		Thread.sleep(2000);
//		// Locate Country drop down using class attribute ending with 'custom-select'
//		Select country = new Select(driver.findElement(By.cssSelector("select[class$='custom-select']")));
//		// Select country using index 30 (31st option)
//		country.selectByIndex(30);
//		Thread.sleep(2000);
//		// Locate Email using name attribute ending with 'Address'
//		driver.findElement(By.cssSelector("input[name$='Address']")).sendKeys("Joy@gmail.com");
//		Thread.sleep(2000);
//		// Locate Password using ID ending with 'word'
//		driver.findElement(By.cssSelector("input[id$='word']")).sendKeys("Joy");
//		Thread.sleep(2000);
//		// Close the browser
//		driver.quit();
//		//Contains *=
//		WebDriver driver = new ChromeDriver();
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.navigate().to("https://qa-automation-practice.netlify.app/register");
//		Thread.sleep(2000);
//		// Locate First Name using ID containing 'Name'
//		driver.findElement(By.cssSelector("input[id*='Name']")).sendKeys("John");
//		Thread.sleep(2000);
//		// Locate Last Name using ID containing 'last'
//		driver.findElement(By.cssSelector("input[id*='last']")).sendKeys("Blessie");
//		Thread.sleep(2000);
//		// Locate Phone Number using placeholder containing 'phone'
//		driver.findElement(By.cssSelector("input[placeholder*='phone']")).sendKeys("9876543210");
//		Thread.sleep(2000);
//		// Locate Country drop down using class attribute containing 'default'
//		Select country = new Select(driver.findElement(By.cssSelector("select[class*='default']")));
//		// Select country using its value attribute
//		country.selectByValue("Belgium");
//		Thread.sleep(2000);
//		// Locate Email using name attribute containing 'Address'
//		driver.findElement(By.cssSelector("input[name*='Address']")).sendKeys("Joy@gmail.com");
//		Thread.sleep(2000);
//		// Locate Password using ID containing 'word'
//		driver.findElement(By.cssSelector("input[id*='word']")).sendKeys("Joy");
//		Thread.sleep(2000);
//		// Close the browser
//		driver.quit();
	}

}
