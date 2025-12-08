//To verify that login page should not accept invalid data
package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class InvalidData {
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

	@Test(dataProvider = "Login")
	void invalidData(String username, String password, String isValid) throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"login-username\"]")).sendKeys(username);
		driver.findElement(By.xpath("//*[@id=\"login-password\"]")).sendKeys(password);
		driver.findElement(By.xpath("//*[@id=\"login-remember\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"login_form\"]/div[5]/div/button")).click();
		if (isValid.equals("1")) {

			String actualErrorTest = driver.findElement(By.xpath("//*[@id=\"main_content\"]/div[1]/ul/li")).getText();
			Assert.assertEquals(actualErrorTest, "Invalid username or password");

		} else {

			String ErrorText = driver.findElement(By.xpath("//*[@id=\"login-username-error\"]")).getText();

			Thread.sleep(3000);
			// System.out.println("Error shown: " + actualErrorText);

			Assert.assertEquals(ErrorText, "Please enter a valid email address.");
		}
	}

	@DataProvider(name = "Login")
	String[][] testData() {
		String[][] arr = new String[3][3];
		arr[0][0] = "com.gamil@123";
		arr[0][1] = "@23";
		arr[0][2] = "1";

		arr[1][0] = "#@$%";
		arr[1][1] = " ";
		arr[1][2] = "2";

		arr[2][0] = "123456";
		arr[2][1] = "4567";
		arr[2][2] = "2";
		return arr;
	}
}
