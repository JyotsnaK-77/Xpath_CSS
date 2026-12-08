package css_xpath_selectors;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Descendant_Child_Selectors {
	//With Descendant Selectors
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://qa-automation-practice.netlify.app/register");
		Thread.sleep(2000);
		// Locate all input elements inside the Register form
		List<WebElement> fields = driver.findElements(By.cssSelector("#registerForm input"));
		fields.get(0).sendKeys("Blessie");
		Thread.sleep(2000);
		fields.get(1).sendKeys("John");
		Thread.sleep(2000);
		fields.get(2).sendKeys("9876543210");
		Thread.sleep(2000);
		//Selecting country from the list box
		Select country = new Select(driver.findElement(By.cssSelector("#countries_dropdown_menu")));
		country.selectByVisibleText("India");
		//Printing all the countries from the list box
		List<WebElement> options = country.getOptions();
		for (WebElement each : options) {
			System.out.println(each.getText());
		}
		Thread.sleep(2000);
		// Descendant Selector: Locate Email using its ID
		driver.findElement(By.cssSelector("#registerForm input#emailAddress")).sendKeys("Joy@gmail.com");
		Thread.sleep(2000);
		// Descendant Selector: Locate Password using its ID
		driver.findElement(By.cssSelector("#registerForm input#password")).sendKeys("Joy");
		Thread.sleep(2000);
		driver.quit();
//	//With Child Selectors
//	public static void main(String[] args) throws Throwable {
//		WebDriver driver = new ChromeDriver();
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.navigate().to("https://qa-automation-practice.netlify.app/register");
//		Thread.sleep(2000);
//		// Child Selector: Locate all input elements that are direct children of div elements inside the Register form
//		List<WebElement> fields = driver.findElements(By.cssSelector("#registerForm>div>input"));
//		fields.get(0).sendKeys("Blessie");
//		Thread.sleep(2000);
//		fields.get(1).sendKeys("John");
//		Thread.sleep(2000);
//		fields.get(2).sendKeys("9876543210");
//		Thread.sleep(2000);
//		//Selecting country from the list box
//				Select country = new Select(driver.findElement(By.cssSelector("#countries_dropdown_menu")));
//				country.selectByVisibleText("India");
//				//Printing all the countries from the list box
//				List<WebElement> options = country.getOptions();
//				for (WebElement each : options) {
//					System.out.println(each.getText());
//				}
//				Thread.sleep(2000);
//		 // Child Selector: Locate Email using its ID
//		driver.findElement(By.cssSelector("#registerForm>div>input#emailAddress")).sendKeys("Joy@gmail.com");
//		Thread.sleep(2000);
//		// Child Selector: Locate Password using its ID
//		driver.findElement(By.cssSelector("#registerForm>div>input#password")).sendKeys("Joy");
//		Thread.sleep(2000);
//		driver.quit();
	}

}
