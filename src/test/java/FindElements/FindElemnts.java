package FindElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FindElemnts {

	WebDriver driver;

	@BeforeMethod
	void setUp() {
		driver = new ChromeDriver();

		driver.get("https://demo.automationtesting.in/Register.html");
	}

	@Test
	void testDropdown() {

		driver.findElement(By.id("checkbox1")).click();
		driver.findElement(By.id("checkbox2")).click();
		driver.findElement(By.id("checkbox3")).click();
//
		List<WebElement> checkBoxes = driver.findElements(By.xpath("//input[@type='checkbox']"));

		for (WebElement webElement : checkBoxes) {
			if (webElement.getDomAttribute("value").equals("Cricket")
					|| webElement.getDomAttribute("value").equals("Hockey")) {
				webElement.click();
			}
		}
//
		driver.findElement(By.id("msdd")).click();

		List<WebElement> languages = driver.findElements(By.xpath("//a[@class='ui-corner-all']"));
		for (WebElement webElement : languages) {

			String text = webElement.getText();

			if (text.equals("Japanese") || text.equals("Korean")) {
				webElement.click();
			}

		}
	}
}