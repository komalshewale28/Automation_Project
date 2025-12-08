package com.wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExplicitWait_demo {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
		driver.get("https://www.flipkart.com/");
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.get("https://demo.automationtesting.in/Alerts.html");
	}

	@Test
	void testExplicit() {
		// driver.get("https://www.hyrtutorials.com/p/waits-demo.html");

		driver.findElement(By.id("btn1")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id("txt1"))).sendKeys("Welcome");

		// driver.get("https://www.flipkart.com/");

		driver.findElement(By.linkText("Gift Cards")).click();
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("the-gift-card-store"));
		wait.until(ExpectedConditions.urlToBe("https://www.flipkart.com/the-gift-card-store"));

		// driver.get("https://demo.automationtesting.in/Frames.html");

		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("singleframe")));
		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("Welcome");

		// driver.get("https://demo.automationtesting.in/Alerts.html");

		driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button")).click();
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();

		//

		FluentWait<WebDriver> wait4 = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(10));
		wait.pollingEvery(Duration.ofSeconds(2));
		wait.ignoring(NoSuchElementException.class);

	}

}
