package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BeforeAfter2 {
	ChromeDriver driver;

	@BeforeMethod
	void SetUp() {
		driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");

	}

	@AfterMethod
	void Down() {

		driver.quit();
	}

	@Test
	void ForgottonPassword() {
		WebElement ele = driver.findElement(By.xpath("//*[@id=\"login_form\"]/div[3]/div/p/a"));
		boolean isdisplay = ele.isDisplayed();

		AssertJUnit.assertTrue(isdisplay);
	}

	@Test(dependsOnMethods = "ForgottonPassword", alwaysRun = true)
	void LoginPageWithValidData() {

		driver.findElement(By.name("username")).sendKeys("komal@gmail.com");
		driver.findElement(By.name("password")).sendKeys("ABC123");
		driver.findElement(By.name("remember")).click();
		driver.findElement(By.name("submit")).click();
		WebElement ele = driver.findElement(By.xpath("//*[@id=\"main_content\"]/div[1]"));
		String actualText = ele.getText();
		String expectedText = "Enter Valid Data";
		AssertJUnit.assertEquals(actualText, expectedText);

	}

	@Test(dependsOnMethods = "LoginPageWithValidData")
	void LoginPagePasswordLength() {
		String passLength = "ABC1234";
		driver.findElement(By.name("username")).sendKeys("komal@gmail.com");
		if (passLength.length() >= 8) {
			driver.findElement(By.name("password")).sendKeys("passLength");

		} else {

			System.out.println("Password length should be minimun 8 character");
		}
		driver.findElement(By.name("remember")).click();
		driver.findElement(By.name("submit")).click();

	}

}
