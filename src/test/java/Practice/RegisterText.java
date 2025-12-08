//Validate that login page should  be displayed Register Text
package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterText {
	WebDriver driver;

	@BeforeMethod
	void SetUp() {

		driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");
	}

	@AfterMethod
	void close() {
		driver.quit();

	}

	@Test
	void RegText() {

		String Actual = driver.findElement(By.linkText("Register")).getText();
		Assert.assertEquals(Actual, "Register");
		System.out.println(Actual);

	}
}
