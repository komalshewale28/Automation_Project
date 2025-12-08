package actionclass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Action_Class_Selenium {
	WebDriver driver;

	@BeforeMethod
	void set() {
		driver = new ChromeDriver();

		// driver.get("https://www.google.com/");
		// driver.get("https://demo.automationtesting.in/Static.html");

		driver.get("https://demo.automationtesting.in/Register.html");
	}

	@Test
	void action() {
//find element with keyboard key 
		// driver.findElement(By.id("APjFqb")).sendKeys("selenium", Keys.ENTER);
		Actions ac = new Actions(driver);
//right click on mouse
		// ac.contextClick().perform();
//click button on mouse

		driver.manage().window().maximize();
		// ac.click(driver.findElement(By.xpath("//*[@id=\"gb\"]/div[2]/div/a"))).perform();
//scroll down and drap nd drop
//		WebElement source1 = driver.findElement(By.id("angular"));
//
//		WebElement target = driver.findElement(By.id("droparea"));
//		WebElement source2 = driver.findElement(By.id("mongo"));
//		ac.dragAndDrop(source1, target).perform();
//		ac.dragAndDrop(source2, target).perform();
//		ac.scrollToElement(driver.findElement(By.xpath("//*[@id=\"footer\"]/div/div/div[2]/a[1]"))).perform();

//copy paste keyboard

		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[1]/input")).sendKeys("komal");
		ac.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		ac.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();

		ac.keyDown(Keys.TAB).perform();
		ac.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
	}
}
