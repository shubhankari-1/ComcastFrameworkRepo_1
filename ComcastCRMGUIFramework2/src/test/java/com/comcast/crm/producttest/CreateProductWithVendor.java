package com.comcast.crm.producttest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtlity;

public class CreateProductWithVendor {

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
				
				//read testscript data from excel file
				String vName=eLib.getDataFromExcel("Products", 1, 2) +jLib.getRandomNumber();
				String pName=eLib.getDataFromExcel("Products", 1, 3);
				
				WebDriver driver = null;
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
				
				//Navigate to vendors
				driver.findElement(By.linkText("More")).click();
				driver.findElement(By.linkText("Vendors")).click();
				
				//click on create organizations
				driver.findElement(By.xpath("//img[@title=\"Create Vendor...\"]")).click();
				
				//enter all the details of the vendors
				driver.findElement(By.name("vendorname")).sendKeys(vName);
				driver.findElement(By.name("button")).click();
				
				//verify Header msg Expected Result
				String headerinfo = driver.findElement(By.xpath("//span[@class=\"lvtHeaderText\"]")).getText();
				if(headerinfo.contains(vName)) {
					System.out.println(vName + " header verified ");
				}else {
					System.out.println(vName + " header not verified ");
				}
				
				Thread.sleep(2000);
				
				//Navigate to Products
				driver.findElement(By.xpath("(//a[text()='Products'])[1]")).click();
				//Click on create product
				driver.findElement(By.xpath("//img[@title=\"Create Product...\"]")).click();
				//Enter all the details of product
				driver.findElement(By.name("productname")).sendKeys(pName);
				driver.findElement(By.xpath("//input[@name=\"vendor_id\"]//following-sibling::img")).click();
				
				//switch to child window
				wLib.switchToTabOnURL(driver, "module=Vendors");
				
				driver.findElement(By.name("search_text")).sendKeys(vName);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+vName+"']")).click();
				
				//switch to parent window
				wLib.switchToTabOnURL(driver, "Products&action");
				
				driver.findElement(By.name("button")).click();
				
				//verify Header msg Expected Result
				String headerinfo1 = driver.findElement(By.xpath("//span[@class=\"lvtHeaderText\"]")).getText();
				if(headerinfo1.contains(pName)) {
					System.out.println(pName + " header verified ");
				}else {
					System.out.println(pName + " header not verified ");
				}
				
				//verify vendor info 
				String vendorName = driver.findElement(By.id("mouseArea_Vendor Name")).getText();
				if (vendorName.contains(vName)) {
					System.out.println(vName + " information verified ");
				} else {
					System.out.println(vName + " information not verified ");
				}
				
				//logout
				Actions act=new Actions(driver);
				act.moveToElement(driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"))).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				driver.quit();

	}

}
