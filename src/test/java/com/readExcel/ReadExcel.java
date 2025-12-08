package com.readExcel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadExcel {
	WebDriver driver;

	@BeforeMethod
	void SetUp() {
		driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/register");

	}

	@AfterMethod
	void down() {

		driver.quit();
	}

	@Test(dataProvider = "RegisterTestData")
	void ReisterPage(String title, String FName, String LName, String Email, String Phone, String Mobile,
			String Password, String CPassword, String isValid) throws InterruptedException {

		driver.findElement(By.name("title")).sendKeys(title);
		driver.findElement(By.id("first_name")).sendKeys(FName);
		driver.findElement(By.id("last_name")).sendKeys(LName);
		driver.findElement(By.id("email")).sendKeys(Email);
		driver.findElement(By.id("phone")).sendKeys(Phone);
		driver.findElement(By.id("mobile")).sendKeys(Mobile);
		driver.findElement(By.id("password")).sendKeys(Password);
		driver.findElement(By.id("passconf")).sendKeys(CPassword);
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("mailing")).click();
		driver.findElement(By.id("register_submit")).click();
		if (isValid.equals("1")) {

			String actualURL = driver.getCurrentUrl();
			System.out.println("CurrentURL: " + actualURL);
			Assert.assertEquals(actualURL, "https://javabykiran.in/other/CC/index.php?_a=account");

		} else if (isValid.equals("2")) {

			String ErrorText = driver.findElement(By.cssSelector("#email-error")).getText();

			Thread.sleep(3000);
			System.out.println("Error shown: " + ErrorText);

			Assert.assertEquals(ErrorText, "Please enter a valid email address.");
		}

		else if (isValid.equals("3")) {

			String PasswordError = driver.findElement(By.xpath("//*[@id=\"passconf-error\"]")).getText();
			System.out.println("Error shown: " + PasswordError);
			Assert.assertEquals(PasswordError, "Your passwords do not match.");
		} else if (isValid.equals("4")) {

			String Error = driver.findElement(By.xpath("//*[@id=\"password-error\"]")).getText();
			System.out.println("Error shown: " + Error);
			Assert.assertEquals(Error, "Please enter at least 6 characters for your password.");
		} else if (isValid.equals("5")) {

			String PhoneError = driver.findElement(By.xpath("//*[@id=\"phone-error\"]")).getText();

			System.out.println("Error shown: " + PhoneError);
			Assert.assertEquals(PhoneError, "Please enter a valid telephone number.");
		} else if (isValid.equals("6")) {

			String FNameError = driver.findElement(By.xpath("//*[@id=\"first_name-error\"]")).getText();
			System.out.println("Error shown: " + FNameError);
			Assert.assertEquals(FNameError, "Please enter your first name.");
		} else if (isValid.equals("7")) {

			String LNameError = driver.findElement(By.xpath("//*[@id=\"last_name-error\"]")).getText();
			System.out.println("Error shown: " + LNameError);
			Assert.assertEquals(LNameError, "Please enter your last name.");
		}
	}

	@DataProvider(name = "RegisterTestData")
	String[][] testData() throws Exception {

		return ReadData.readExcelData();
	}

}
