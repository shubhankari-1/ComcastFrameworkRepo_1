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
import com.comcast.crm.objectrepository.HomePage;
import com.comcast.crm.objectrepository.LoginPage;

public class CreateContactWithSupportDateTestWithPom {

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
				String lastName=eLib.getDataFromExcel("contact", 4, 2)+jLib.getRandomNumber();
		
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
		hp.getContactLink().click();
		//step-3:Click on create organization
		ContactsPage cp=new ContactsPage(driver);
		cp.getCreateContactBtn().click();
		//step-4:enter all the details of the organization
		String startDate = jLib.getSystemDateYYYYDDMM();
		String endDate = jLib.getRequiredDateYYYYDDMM(30);
		CreatingNewContactsPage ccp=new CreatingNewContactsPage(driver);
		ccp.createContactWithSupportDate(lastName, startDate, endDate);
		
		
		
	
		
		//verify start date and end date info expected result
		String actStartDate=driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if(actStartDate.equals(startDate)) {
			System.out.println(startDate + " information is verified==PASS");
		}else {
			System.out.println(startDate + " information is not verified==FAIL");
		}
		String actEndDate=driver.findElement(By.id("dtlview_Support End Date")).getText();
		if(actEndDate.equals(endDate)) {
			System.out.println(endDate + " information is verified==PASS");
		}else {
			System.out.println(endDate + " information is not verified==FAIL");
		}
		//logout
		
		hp.logout();
		driver.quit();

	}

}
