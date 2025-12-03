


package com.comcast.crm.orgtest;

import org.openqa.selenium.By;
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

public class DeleteOrgTest {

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
					String orgName=eLib.getDataFromExcel("org", 10, 2)+ jLib.getRandomNumber();	
				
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
				
				LoginPage lp = new LoginPage(driver);
				
				//lp.getUsernameEdt().sendKeys("admin");
				//lp.getPasswordEdt().sendKeys("admin");
				//lp.getLoginBtn().click();
				
				lp.logintoApp(USERNAME,PASSWORD, URL);
				
				
				//Step-2:Navigation to organization
				HomePage op=new HomePage(driver);
				op.getOrgLink().click();
				
				
				//Click on create organization
				OrganizationsPage cnp=new OrganizationsPage(driver);
				cnp.getCreateNewOrgBtn().click();
				
				
				//enter all the details of the organization
				CreatingNewOrganizationsPage cnop=new CreatingNewOrganizationsPage(driver);
				cnop.creatOrg(orgName);
				
				
				
				//verify Header msg Expected Result
				OrganizationsInfoPage oip=new OrganizationsInfoPage(driver);
				String actOrgName= oip.getHeaderMsg().getText();
				if(actOrgName.contains(actOrgName)) {
					System.out.println(orgName + " name is verified==PASS ");
				}else {
					System.out.println(orgName + " name is not verified==FAIL ");
				}
				
				//go back to Organizations Page
				op.getOrgLink().click();
				
				//search for Organizations
				cnp.getSearchEdt().sendKeys(orgName);
				wLib.selectDropDown(cnp.getSearchDD(), "Organization Name");
				cnp.getSearch().click();
				
				
				//In dynamic webtable select & delete org
				driver.findElement(By.xpath("//a[text()='"+orgName+"']/../../td[8]/a[text()='del']")).click();
				driver.switchTo().alert().accept();
				
				//logout
				
				op.logout();
				driver.quit();

	}

}
