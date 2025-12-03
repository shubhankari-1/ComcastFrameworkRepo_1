package com.comcast.crm.producttest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtlity;

public class CreateProductWithManufacturer {

	public static void main(String[] args) throws Throwable {
		//read common data from properties file
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
		WebDriverUtlity wLib=new WebDriverUtlity();
		
				
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		
		//read data from excel
		String mName=eLib.getDataFromExcel("Products",4,2) ;
		String pName=eLib.getDataFromExcel("Products", 4, 3)+jLib.getRandomNumber();;
		
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else {
			driver=new ChromeDriver();
		}
		driver.manage().window().maximize();
		//Step to login app
		wLib.waitForPageToLoad(driver);
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		//Naviagte to Products
		driver.findElement(By.xpath("(//a[text()='Products'])[1]")).click();
		//Click on create product
		driver.findElement(By.xpath("//img[@title=\"Create Product...\"]")).click();
		//Enter all the details of product
		driver.findElement(By.name("productname")).sendKeys(pName);
		WebElement webSel1 = driver.findElement(By.name("manufacturer"));
		Select sel=new Select(webSel1);
		sel.selectByVisibleText(mName);
		driver.findElement(By.name("button")).click();
		
		//verify header msg
		String headerinfo = driver.findElement(By.xpath("//span[@class=\"lvtHeaderText\"]")).getText();
		if(headerinfo.contains(pName)) {
			System.out.println(pName + " header verified ");
		}else {
			System.out.println(pName + " header not verified ");
		}
		
		//verify manufacturer info
		String manFacturer = driver.findElement(By.id("dtlview_Manufacturer")).getText();
		if(manFacturer.contains(mName)) {
			System.out.println(mName + " information verified ");
		}else {
			System.out.println(mName + " information not verified ");
		}
		
		//logout
		Actions act=new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		driver.quit();

	}

}
