package takeScreenShot;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.comcast.crm.generic.webdriverutility.WebDriverUtlity;

public class TakesScreenShot {

	public static void main(String[] args) throws IOException {
		WebDriverUtlity wLib=new WebDriverUtlity();
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		wLib.takeScreenshot(driver, "Homepage");
		driver.findElement(By.id("small-searchterms")).sendKeys("mobile");
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
		wLib.takeScreenshot(driver, "SearchPage");
		driver.close();

	}

}
