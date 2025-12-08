package com.readExcel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadLogin {

	WebDriver driver;

	@BeforeMethod
	void setup() {

		driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");
	}

	@AfterMethod
	void down() {
		driver.quit();
	}

	@Test(dataProvider = "LoginTestData")
	void login(String username, String Password, String isValid) throws InterruptedException {
		driver.findElement(By.id("login-username")).sendKeys(username);
		driver.findElement(By.id("login-password")).sendKeys(Password);
		driver.findElement(By.id("login-remember")).click();
		driver.findElement(By.cssSelector("#login_form > div:nth-child(7) > div > button")).click();
		if (isValid.equals("1")) {

			String actualURL = driver.getCurrentUrl();
			System.out.println("CurrentURL: " + actualURL);
			Assert.assertEquals(actualURL, "https://javabykiran.in/other/CC/index.php?_a=account");

		} else if (isValid.equals("2")) {

			String ErrorText = driver.findElement(By.cssSelector("#login-username-error")).getText();

			Thread.sleep(3000);
			System.out.println("Error shown: " + ErrorText);

			Assert.assertEquals(ErrorText, "Please enter a valid email address.");
		} else if (isValid.equals("3")) {

			String PasswordError = driver.findElement(By.xpath("//*[@id=\"login-password-error\"]")).getText();
			System.out.println("Error shown: " + PasswordError);
			Assert.assertEquals(PasswordError, "Please enter a password.");

		}
	}

	@DataProvider(name = "LoginTestData")
	String[][] testData() throws Exception {

		return ReadData.readExcelData();
	}
}
