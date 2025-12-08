package com.alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertDemo {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");

	}

	@Test
	void testAlert() throws InterruptedException {
		//

//		driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button")).click();
//		Thread.sleep(4000);
//
//		driver.switchTo().alert().accept();
		//

//		driver.findElement(By.linkText("Alert with OK & Cancel")).click();
//		Thread.sleep(4000);
//
//		driver.findElement(By.xpath("//*[@id=\"CancelTab\"]/button")).click();
//		Thread.sleep(4000);
//		driver.switchTo().alert().dismiss();
		//

		driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button")).click();
		Thread.sleep(4000);

		driver.switchTo().alert().sendKeys("Komalss");
		Thread.sleep(4000);
		String alertText = driver.switchTo().alert().getText();
		System.out.println(alertText);
		driver.switchTo().alert().accept();
	}
}
