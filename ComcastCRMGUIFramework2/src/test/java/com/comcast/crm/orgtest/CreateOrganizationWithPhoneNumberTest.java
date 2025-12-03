package com.comcast.crm.orgtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtlity;
import com.comcast.crm.objectrepository.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepository.HomePage;
import com.comcast.crm.objectrepository.LoginPage;
import com.comcast.crm.objectrepository.OrganizationsInfoPage;
import com.comcast.crm.objectrepository.OrganizationsPage;

public class CreateOrganizationWithPhoneNumberTest {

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
				String orgName = eLib.getDataFromExcel("org", 7, 2)	+jLib.getRandomNumber();
				String phoneNumber = eLib.getDataFromExcel("org", 7, 3);
				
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
				
				LoginPage lp = new LoginPage(driver);
				lp.logintoApp(USERNAME,PASSWORD, URL);
				
				//Step-2:Navigation to organization
				HomePage op=new HomePage(driver);
				op.getOrgLink().click();
				
				//step-3:Click on create organization
				OrganizationsPage cnp=new OrganizationsPage(driver);
				cnp.getCreateNewOrgBtn().click();
				
				
				//step-4:enter all the details of the organization
				CreatingNewOrganizationsPage cnop=new CreatingNewOrganizationsPage(driver);
				cnop.createOrg(orgName,phoneNumber);
				
				
				
				
				//verify Header phone number info expected result
				OrganizationsInfoPage oip=new OrganizationsInfoPage(driver);
				
				String actPhoneNumber= oip.getPhoneMsg().getText();
				if(actPhoneNumber.equals(phoneNumber)) {
					System.out.println(phoneNumber + " information is verified==PASS");
				}else {
					System.out.println(phoneNumber + " information is not verified==FAIL");
				}
				
				//logout
				op.logout();
				driver.quit();

	}

}
