package com.comcast.crm.contacttest;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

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

public class CreateContactTest2 extends BaseClass {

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
		String actLastName = cip.getHeaderMsg().getText();
		if (actLastName.equals(lastName)) {
			System.out.println(lastName + " information is verified==PASS");
		} else {
			System.out.println(lastName + " information is not verified==FAIL");
		}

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
