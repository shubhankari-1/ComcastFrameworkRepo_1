package com.comcast.crm.contacttest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepository.ContactsInfoPage;
import com.comcast.crm.objectrepository.ContactsPage;
import com.comcast.crm.objectrepository.CreatingNewContactsPage;
import com.comcast.crm.objectrepository.HomePage;
/**
 * 
 * @author Shubhankari Dash
 * 
 */

public class CreateContactTest4 extends BaseClass {

	@Test(groups = "smokeTest")
	public void createContactTest() throws Throwable {

		/* read testscript data from excel file */ 
		String lastName = eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber();

		// Step-2:Navigation to contact
		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();;

		// step-3:Click on create contact
		ContactsPage cnp = new ContactsPage(driver);
		cnp.getCreateContactBtn().click();
		// step-4:enter all the details of the contact
		CreatingNewContactsPage cncp = new CreatingNewContactsPage(driver);
		cncp.creatContact(lastName);

		// verify Header phone number info expected result
		ContactsInfoPage cip = new ContactsInfoPage(driver);
		String actHeader = cip.getHeaderMsg().getText();
		boolean status = actHeader.contains(lastName);
		Assert.assertEquals(status, true);
		
		//verify phone msg
		String actLastName=cip.getPhonemsg().getText();
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(actLastName, lastName);
		

	}
	@Test(groups = "regressionTest")
	public void createContactWithsupportDateTest() throws Throwable {
		String lastName=eLib.getDataFromExcel("contact", 4, 2)+jLib.getRandomNumber();
		HomePage hp=new HomePage(driver);
		hp.getContactLink().click();
		ContactsPage cp=new ContactsPage(driver);
		cp.getCreateContactBtn().click();
		String startDate = jLib.getSystemDateYYYYDDMM();
		String endDate = jLib.getRequiredDateYYYYDDMM(30);
		CreatingNewContactsPage ccp=new CreatingNewContactsPage(driver);
		ccp.createContactWithSupportDate(lastName, startDate, endDate);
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
	}
	
	

}
