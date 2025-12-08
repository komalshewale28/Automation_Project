package dynamicxpath.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Dynamic_xpath {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

	}

	@Test
	void testrediff() {
		driver.findElement(By.xpath("//input[@placeholder=\"Enter your full name\"]")).sendKeys("Komal");
		driver.findElement(By.xpath("//*[@placeholder=\"Enter Rediffmail ID\"]")).sendKeys("Komal@gmail.com");
		driver.findElement(By.xpath("//*[contains(@placeholder,'Enter password')]")).sendKeys("Komal@1234");
		driver.findElement(By.xpath("//input[@placeholder='Retype password' and @id='newpasswd1']"))
				.sendKeys("Komal@1234");
		driver.findElement(By.xpath("//input[@placeholder='Entry recovery email' or @type='email']"))
				.sendKeys("Komal@gmail.com");
		driver.findElement(By.xpath("//input[@id=\"mobno\"]")).sendKeys("0000000000");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[11]/div/select")).sendKeys("nasik");

	}

}
