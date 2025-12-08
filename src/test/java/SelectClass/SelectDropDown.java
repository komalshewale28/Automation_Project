package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SelectDropDown {
	WebDriver driver;

	@BeforeMethod
	void set() {
		driver = new ChromeDriver();

		driver.get("https://demo.automationtesting.in/Register.html");
	}

	@Test
	void testDropDown() {
		WebElement ele = driver.findElement(By.id("Skills"));
		Select sc = new Select(ele);

		// sc.selectByIndex(4);
		// sc.selectByContainsVisibleText("C++");

		// sc.selectByValue("Client Support");
		List<WebElement> allvalues = sc.getOptions();
		for (WebElement value : allvalues) {
			System.out.println(value.getText());
		}
		WebElement value = sc.getFirstSelectedOption();
		System.out.println(value.getText());

	}
}
