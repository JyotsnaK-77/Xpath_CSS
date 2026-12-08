package css_xpath_selectors;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Pseudo_Selectors {

	public static void main(String[] args) throws Throwable {
//		//nth-child and last child
//		WebDriver driver = new ChromeDriver();
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.navigate().to("https://qa-automation-practice.netlify.app/register");
//		Thread.sleep(2000);
//		 // Enter First Name
//        // #firstName is the ID of the input field
//        // :nth-child(2) because input is the second child of its parent div
//		driver.findElement(By.cssSelector("#firstName:nth-child(2)")).sendKeys("Blessie");
//		Thread.sleep(1000);
//		// Enter Last Name
//        // #lastName is the ID of the input field
//        // :last-child because input is the last child of its parent div
//		driver.findElement(By.cssSelector("#lastName:last-child")).sendKeys("John");
//		Thread.sleep(1000);
//		// Enter Phone Number
//        // #phone is the ID of the input field
//        // :nth-child(2) because input is the second child of its parent div
//		driver.findElement(By.cssSelector("#phone:nth-child(2)")).sendKeys("9876543210");
//		Thread.sleep(1000);
//		// Select Country
//        // #countries_dropdown_menu is the ID of the select dropdown
//        // :last-child because select is the last child of its parent div
//		Select countries = new Select(driver.findElement(By.cssSelector("#countries_dropdown_menu:last-child")));
//		 // Select India using visible text
//		countries.selectByVisibleText("India");
//		Thread.sleep(1000);
//		// Enter Email Address
//        // #emailAddress is the ID of the input field
//        // :nth-child(2) because input is the second child of its parent div
//		driver.findElement(By.cssSelector("#emailAddress:nth-child(2)")).sendKeys("Joy@gmail.com");
//		Thread.sleep(1000);
//		// Enter Password
//        // #password is the ID of the input field
//        // :last-child because input is the last child of its parent div
//		driver.findElement(By.cssSelector("#password:last-child")).sendKeys("Joy");
//		Thread.sleep(1000);
//        // Click Register button
//        // #registerBtn is the ID of the button
//        // :last-child because button is the last child of the form
//		driver.findElement(By.cssSelector("#registerBtn:last-child")).click();
//		Thread.sleep(1000);
//		driver.quit();
		//nth-of-type
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://qa-automation-practice.netlify.app/register");
		Thread.sleep(2000);
		// Find all elements having class form-control
        // :nth-of-type(1) selects the first element of its tag type
        // inside each respective parent div
		List<WebElement> fields= driver.findElements(By.cssSelector(".form-control:nth-of-type(1)"));
		 // Enter First Name using index 0
		fields.get(0).sendKeys("Blessie");
		Thread.sleep(1000);
		// Enter Last Name using index 1
		fields.get(1).sendKeys("Joy");
		Thread.sleep(1000);
		// Enter Phone Number using index 2
		fields.get(2).sendKeys("9876543210");
		Thread.sleep(1000);
		// Select Country
        // select is the HTML tag
        // browser-default and custom-select are classes
        // countries_dropdown_menu is the ID
        // :nth-of-type(1) selects the first select element
        // inside its parent div
		new Select(driver.findElement(By.cssSelector("select.browser-default.custom-select#countries_dropdown_menu:nth-of-type(1)"))).selectByIndex(50);
		Thread.sleep(1000);
		// Enter Email Address
        // placeholder is an attribute
        // *= means the attribute value contains the given text
        // :nth-of-type(1) selects the first input element of its type
		driver.findElement(By.cssSelector("input[placeholder*='email']:nth-of-type(1)")).sendKeys("Joy@gmail.com");
		Thread.sleep(1000);
		// Enter Password
        // #password identifies the input using its ID
        // :nth-of-type(1) selects the first input element of its type
		driver.findElement(By.cssSelector("#password:nth-of-type(1)")).sendKeys("Joy");
		Thread.sleep(1000);
		// Click Register button
        // #registerForm identifies the form
        // button identifies the button element
        // :nth-of-type(1) selects the first button inside the form
		driver.findElement(By.cssSelector("#registerForm button:nth-of-type(1)")).click();
		Thread.sleep(1000);
		// Close the browser
		driver.quit();		
		
	}

}
