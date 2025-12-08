//To validate that login page is displayed register button
package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterButton {
	WebDriver driver;

	@BeforeMethod
	void setup() {

		driver = new ChromeDriver();

		driver.get("https://javabykiran.in/other/CC/login");
	}

	@AfterMethod
	void close() {

		driver.quit();
	}

	@Test
	void RegButton() {
		boolean isDisplayed = driver.findElement(By.xpath("//*[@id=\"main_content\"]/div[1]/div[2]/a")).isDisplayed();
		Assert.assertTrue(isDisplayed, "Register Button is displayed");
		System.out.println("Button is Displayed" + "   " + isDisplayed);
	}
}
