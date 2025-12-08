package screenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestTakeSST {

	WebDriver driver;

	@BeforeMethod
	void setup() {

		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}

	@Test
	void testTakesScreenshot() throws IOException {
		driver.findElement(By.name("username")).sendKeys("student123");
		driver.findElement(By.name("password")).sendKeys("Password12345");
		driver.findElement(By.id("submit")).click();

		String errorText = driver.findElement(By.id("error")).getText();

		SoftAssert sf = new SoftAssert();
		sf.assertEquals(errorText, "Invalid Credential");

		TakesScreenshot tks = (TakesScreenshot) driver;
		File source = tks.getScreenshotAs(OutputType.FILE);
		File target = new File("C:\\AutomationTesting\\Automation\\target\\sst.png");

		FileHandler.copy(source, target);

	}
}
