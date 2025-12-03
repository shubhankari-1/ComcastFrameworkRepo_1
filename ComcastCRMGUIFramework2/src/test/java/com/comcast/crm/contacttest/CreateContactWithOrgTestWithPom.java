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
import com.comcast.crm.objectrepository.ContactsPage;
import com.comcast.crm.objectrepository.CreatingNewContactsPage;
import com.comcast.crm.objectrepository.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepository.HomePage;
import com.comcast.crm.objectrepository.LoginPage;
import com.comcast.crm.objectrepository.OrganizationsPage;

public class CreateContactWithOrgTestWithPom {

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
		LoginPage lp=new LoginPage(driver);
		lp.logintoApp(URL, USERNAME, PASSWORD);
		//Step-2:Navigation to organization
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		//Step-3:Click on create organization
		OrganizationsPage cnp=new OrganizationsPage(driver);
		cnp.getCreateNewOrgBtn().click();
		//Step-4:enter all the details of the organization
		CreatingNewOrganizationsPage cnop=new CreatingNewOrganizationsPage(driver);
		cnop.creatOrg(orgName);
		
		//verify Header msg Expected Result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerinfo.contains(orgName)) {
			System.out.println(orgName + "header verified==PASS");
		}else {
			System.out.println(orgName + "header is not verified==FAIL");
		}
		
		//step-5: navigate to contact module
				hp.getContactLink().click();
				//step-6:Click on create organization
				ContactsPage cp=new ContactsPage(driver);
				cp.getCreateContactBtn().click();
				//step-7:enter all the details of the organization
				CreatingNewContactsPage ccp=new CreatingNewContactsPage(driver);
				ccp.createContactWithOrg(contactLastName);
				
				
				 //switch to child window
				
				
					
			
				
				
				
				//switch to parent window
				
				
				
				//driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
				
				//verify Header phone number info expected result
				/* headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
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
				
				driver.quit(); */


	}

}
