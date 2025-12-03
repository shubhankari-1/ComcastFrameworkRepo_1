package practice.test;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;

public class GetProductInfoTest {
	  
	@Test(dataProvider = "getData")
	public void getProductInfoTest(String brandName, String productName) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("http://amazon.in");
		
		
		//Search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
		
		Thread.sleep(4000);
		
		
			System.out.println("searching price for :"+productName);
			
		       String xpath = "//span[text()='"+productName+"']/../../../../div[3]/div[1]/div/div[1]/div[1]/div/a/span/span[2]/span[2]";
				
				String price = driver.findElement(By.xpath(xpath)).getText();
				System.out.println( productName+price);
		
				
		driver.quit();
		
	}
	@DataProvider
	public Object[][] getData() throws Throwable{
		ExcelUtility eLib=new ExcelUtility();
		int rowCount=eLib.getRowcount("product");
		
		Object[][] objectArr=new Object[rowCount][2];
		
		for(int i=0;i<rowCount;i++) {
		objectArr[i][0]=eLib.getDataFromExcel("product", i+1, 0);
		objectArr[i][1]=eLib.getDataFromExcel("product", i+1, 1);
		System.out.println("r:"+rowCount);
		
		
		}
		
		return objectArr;
		
	}
}
