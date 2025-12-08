package com.WebTable;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebTable_Demo {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");

	}

	@Test
	void webtabledemo() {

//		for (int i = 1; i <= 7; i++) {
//			String columns = driver
//					.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/thead/tr/th[" + i + "]"))
//					.getText();
//			System.out.println(columns);
//
//		}
		List<WebElement> allrows = driver
				.findElements(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr"));
		List<WebElement> allcolumns = driver
				.findElements(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/thead/tr/th"));

		for (int i = 1; i <= allrows.size(); i++) {
			for (int j = 1; j <= allcolumns.size(); j++) {
				String tableData =driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr["+i+"]/td["+j+"]")).getText();
				System.out.print(tableData + " || ");
			}
			System.out.println();
		}
	}

}
