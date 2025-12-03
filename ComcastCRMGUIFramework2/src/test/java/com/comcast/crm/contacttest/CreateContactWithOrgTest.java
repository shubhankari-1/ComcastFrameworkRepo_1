package com.comcast.crm.contacttest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtlity;

public class CreateContactWithOrgTest {

	public static void main(String[] args) throws Throwable {
		/* Create Object */
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
		WebDriverUtlity wLib=new WebDriverUtlity();
		
		
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		
		
		
		
		//read testscript data from excel file
				String orgName = eLib.getDataFromExcel("contact", 7, 2)+jLib.getRandomNumber();
				String contactLastName=eLib.getDataFromExcel("contact", 7, 3);
		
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
		//Step-2:Navigation to organization
		driver.findElement(By.linkText("Organizations")).click();
		//Step-3:Click on create organization
		driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
		//Step-4:enter all the details of the organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		
		//verify Header msg Expected Result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerinfo.contains(orgName)) {
			System.out.println(orgName + "header verified==PASS");
		}else {
			System.out.println(orgName + "header is not verified==FAIL");
		}
		
		//step-5: navigate to contact module
				driver.findElement(By.linkText("Contacts")).click();
				//step-6:Click on create organization
				driver.findElement(By.xpath("//img[@title=\"Create Contact...\"]")).click();
				//step-7:enter all the details of the organization
				driver.findElement(By.name("lastname")).sendKeys(contactLastName);
				driver.findElement(By.xpath("//input[@name=\"account_name\"]/following-sibling::img")).click();
				
				//switch to child window
				wLib.switchToTabOnURL(driver, "module=Accounts");
				
					
			
				
				driver.findElement(By.name("search_text")).sendKeys(orgName);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
				
				//switch to parent window
				wLib.switchToTabOnURL(driver, "Contacts&action");

				
				driver.findElement(By.name("button")).click();
				
				
				//driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
				
				//verify Header phone number info expected result
				 headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(headerinfo.contains(contactLastName)) {
					System.out.println(contactLastName + "header verified==PASS");
				}else {
					System.out.println(contactLastName + "header is not verified==FAIL");
				}
				
				//verify Header orgName info expected result
				String actOrgName=driver.findElement(By.id("mouseArea_Organization Name")).getText();
				System.out.println(actOrgName);
				if(actOrgName.trim().equals(orgName)) {
					System.out.println(orgName + "information is created==PASS");
				}else {
					System.out.println(orgName + "information is not created==FAIL");
				}
				
				driver.quit();


	}

}
