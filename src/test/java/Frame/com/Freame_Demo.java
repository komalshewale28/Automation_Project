package Frame.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Freame_Demo {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
	}

	@Test
	void testFrame() throws InterruptedException {

//		driver.switchTo().frame(0);
//		Thread.sleep(4000);
//		driver.switchTo().frame("singleframe");

		WebElement ele = driver.findElement(By.xpath("//*[@id=\"singleframe\"]"));
		driver.switchTo().frame(ele);

		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("Welcome");

		driver.switchTo().defaultContent();
		driver.switchTo().parentFrame();
		driver.findElement(By.linkText("Iframe with in an Iframe")).click();
	}
}
