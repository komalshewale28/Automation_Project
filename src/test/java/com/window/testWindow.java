package com.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class testWindow {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
	}

	@Test
	void test() {

		driver.findElement(By.linkText("Myntra")).click();
		driver.findElement(By.linkText("Shopsy")).click();

//		String windid = driver.getWindowHandle();
//		System.out.println(windid);

		Set<String> windowSet = driver.getWindowHandles();

		List<String> windowList = new ArrayList<String>(windowSet);
		driver.switchTo().window(windowList.get(2));

		// driver.findElement(By.xpath("//*[@id=\"desktop-header-cnt\"]/div[2]/div[3]/input")).sendKeys("Shoes
		// for men",Keys.ENTER);

		System.out.println(driver.getTitle());
		driver.quit();

	}

}
