package css_xpath_selectors;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Grouping_CSS_Selectors {

	public static void main(String[] args) throws Throwable {
		//Grouping Selectors with ID
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://qa-automation-practice.netlify.app/auth_ecommerce");
		Thread.sleep(2000);
		List<WebElement> fields = driver.findElements(By.cssSelector("#email,#password,#submitLoginBtn"));
		fields.get(0).sendKeys("admin@admin.com");
		Thread.sleep(1000);
		fields.get(1).sendKeys("admin123");
		Thread.sleep(1000);
		fields.get(2).click();
		Thread.sleep(1000);
		driver.quit();
//	    //Grouping Selectors with Class
//		WebDriver driver = new ChromeDriver();
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.navigate().to("https://qa-automation-practice.netlify.app/auth_ecommerce");
//		Thread.sleep(2000);
//		List<WebElement> fields = driver.findElements(By.cssSelector(".form-control,.btn.btn-primary"));
//		fields.get(0).sendKeys("admin@admin.com");
//		Thread.sleep(1000);
//		fields.get(1).sendKeys("admin123");
//		Thread.sleep(1000);
//		fields.get(2).click();
//		Thread.sleep(1000);
//		driver.quit();
//		//Grouping with Attributes
//		WebDriver driver = new ChromeDriver();
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.navigate().to("https://qa-automation-practice.netlify.app/auth_ecommerce");
//		Thread.sleep(2000);
//		List<WebElement> fields = driver.findElements(By.cssSelector("input[type='email'],input[name='password'],button[test-data='submitBtn']"));
//		fields.get(0).sendKeys("admin@admin.com");
//		Thread.sleep(1000);
//		fields.get(1).sendKeys("admin123");
//		Thread.sleep(1000);
//		fields.get(2).click();
//		Thread.sleep(1000);
//		driver.quit();
//		//Grouping with Different Selectors
//		WebDriver driver = new ChromeDriver();
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.navigate().to("https://qa-automation-practice.netlify.app/auth_ecommerce");
//		Thread.sleep(2000);
//		List<WebElement> fields = driver.findElements(By.cssSelector("input#email,#password,button[id='submitLoginBtn']"));
//		fields.get(0).sendKeys("admin@admin.com");
//		Thread.sleep(1000);
//		fields.get(1).sendKeys("admin123");
//		Thread.sleep(1000);
//		fields.get(2).click();
//		Thread.sleep(1000);
//		driver.quit();
	}
}
