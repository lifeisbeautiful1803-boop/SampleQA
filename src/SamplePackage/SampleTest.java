package SamplePackage;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleTest {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.getProperty("WebDriver.chrome.driver","C:\\Users\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://png2pdf.com/");
		
		driver.findElement(By.cssSelector("[class='button__text'")).click();
		Thread.sleep(5000);
		ProcessBuilder pb = new ProcessBuilder("C:\\Users\\Dell\\Desktop\\AutoIT\\script.exe");
	    pb.start();

	        System.out.println("AutoIT script executed successfully.");

	}

}
