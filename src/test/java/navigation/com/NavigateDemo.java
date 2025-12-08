package navigation.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NavigateDemo {
	@Test
	void testNavigate() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://javabykiran.in/other/CC/");

		driver.findElement(By.linkText("Login")).click();

		Navigation nvg = driver.navigate();
		Thread.sleep(3000);

		nvg.back();
		Thread.sleep(3000);
		nvg.forward();
		Thread.sleep(3000);

		nvg.refresh();
	}
}
