package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

public class SecondTest {

	@Test(enabled = false)
	void ForgottonPassword() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");
		WebElement ele = driver.findElement(By.xpath("//*[@id=\"login_form\"]/div[3]/div/p/a"));
		boolean isdisplay = ele.isDisplayed();

		AssertJUnit.assertTrue(isdisplay);
	}

	@Test(enabled = false)
	void LoginPageWithValidData() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");

		driver.findElement(By.name("username")).sendKeys("komal@gmail.com");
		driver.findElement(By.name("password")).sendKeys("ABC1234");
		driver.findElement(By.name("remember")).click();
		driver.findElement(By.name("submit")).click();
		String actualresult = driver.getCurrentUrl();
		String expectedresult = "https://javabykiran.in/other/CC/index.php?_a=account";
		AssertJUnit.assertEquals(actualresult, expectedresult);

	}

	@Test(enabled = false)
	void ReisterPage() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/register");

		driver.findElement(By.name("title")).sendKeys("Miss");
		driver.findElement(By.id("first_name")).sendKeys("Komals");
		driver.findElement(By.id("last_name")).sendKeys("Shewale");
		driver.findElement(By.id("email")).sendKeys("komal1@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("7777777778");
		driver.findElement(By.id("mobile")).sendKeys("1234567810");
		driver.findElement(By.id("password")).sendKeys("AB1234");
		driver.findElement(By.id("passconf")).sendKeys("AB1234");
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("mailing")).click();
		driver.findElement(By.id("register_submit")).click();
		String actualresult = driver.getCurrentUrl();
		String expectedresult = "https://javabykiran";
		AssertJUnit.assertEquals(actualresult, expectedresult);
	}

	@Test
	void SearchBOox() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/register");

		driver.findElement(By.xpath("//*[@id=\"top_header\"]/div[2]/div[2]/div/div/form/div/div[1]/input"))
				.sendKeys("vivo");

		driver.findElement(By.cssSelector(
				"#top_header > div.small-8.large-9.columns.nav-boxes > div.row.show-for-medium-up > div > div > form > div > div.small-2.large-1.columns > button > svg"))
				.click();
		String actualResult = driver.getCurrentUrl();
		String expectedKeyword = "vivo";
		AssertJUnit.assertTrue(actualResult.contains(expectedKeyword));

	}
}
