import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.openqa.selenium.interactions.*;

public class ActionsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("Webdriver.chrome.driver", "C://Users/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.findElement(By.className("a-button-text")).click();

		WebElement signIn = driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));

		
		Actions a = new Actions(driver);
		a.moveToElement(signIn).build().perform();

		a.moveToElement(searchBox).click().keyDown(Keys.SHIFT).sendKeys("Hello").build().perform();

		System.out.println("End of test");

	}

}
