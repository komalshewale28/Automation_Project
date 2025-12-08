package com.Data;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestData {
	WebDriver driver;

	@BeforeMethod
	void SetUp() {
		driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");

	}

	@Test(dataProvider = "LoginTestData")
	void LoginTestData(String username, String password, String isValid) throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"login-username\"]")).sendKeys(username);
		driver.findElement(By.xpath("//*[@id=\"login-password\"]")).sendKeys(password);
		driver.findElement(By.xpath("//*[@id=\"login-remember\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"login_form\"]/div[5]/div/button")).click();

		if (isValid.equals("1")) {

			Assert.assertEquals(driver.getCurrentUrl(), "https://javabykiran.in/other/CC/index.php?_a=account");

		} else if (isValid.equals("2")) {

			String actualErrorText = driver.findElement(By.xpath(
					"//*[@id=\"main_content\"]/div[1]|//*[@id=\"login-username-error\"] | //*[@id=\"login-password-error\"]"))
					.getText();

			Thread.sleep(3000);
			System.out.println("Error shown: " + actualErrorText);

			Assert.assertTrue(actualErrorText.contains("Invalid username or password")
					|| actualErrorText.contains("Please enter a valid email address")
					|| actualErrorText.contains("Please enter a password"), "Unexpected error message!");
		}
	}

	@DataProvider(name = "LoginTestData")
	String[][] testData() {
		String[][] arr = new String[4][3];
		arr[0][0] = "Komal@gmail.com";
		arr[0][1] = "ABC1234";
		arr[0][2] = "1";

		arr[1][0] = "Koma12@gmail.com";
		arr[1][1] = "ABC";
		arr[1][2] = "2";

		arr[2][0] = "";
		arr[2][1] = "";
		arr[2][2] = "2";

		arr[3][0] = "@#";
		arr[3][1] = "@#";
		arr[3][2] = "2";

		return arr;

	}

}
