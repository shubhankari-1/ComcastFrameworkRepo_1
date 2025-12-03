package com.comcast.crm.orgtest;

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

public class CreateOrganizationTest {

	public static void main(String[] args) throws Throwable   {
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
					String orgName=eLib.getDataFromExcel("org", 1, 2)+ jLib.getRandomNumber();	
				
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
				//Step to login app
				wLib.waitForPageToLoad(driver);
				driver.get(URL);
				driver.findElement(By.name("user_name")).sendKeys(USERNAME);
				driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
				driver.findElement(By.id("submitButton")).click();
				//Step-2:Navigation to organization
				driver.findElement(By.linkText("Organizations")).click();
				//Click on create organization
				driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
				//enter all the details of the organization
				driver.findElement(By.name("accountname")).sendKeys(orgName);
				driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
				
				//verify Header msg Expected Result
				String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(headerinfo.contains(orgName)) {
					System.out.println(orgName + "header verified==PASS");
				}else {
					System.out.println(orgName + "header is not verified==FAIL");
				}
				//verify Header orgname info Expected Result
				String actOrgName=driver.findElement(By.id("dtlview_Organization Name")).getText();
				if(actOrgName.equals(orgName)) {
					System.out.println(orgName + "information is created==PASS");
				}else {
					System.out.println(orgName + "information is not created==FAIL");
				}
				
				//logout
				Actions act=new Actions(driver);
				act.moveToElement(driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"))).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				driver.quit();

	}

}
