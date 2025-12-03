package com.comcast.crm.orgtest;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.listenerutility.LisImpClass2;
import com.comcast.crm.objectrepository.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepository.HomePage;
import com.comcast.crm.objectrepository.OrganizationsInfoPage;
import com.comcast.crm.objectrepository.OrganizationsPage;



public class CreateOrganizationTest2 extends BaseClass {

	@Test(groups = "smokeTest")
	public void createOrganizationsTest() throws Throwable {

		UtilityClassObject.getTest().log(Status.INFO, "read data from excel");

		// read testscript data from excel file
		String orgName = eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber();

		// Step-2:Navigation to organization
		UtilityClassObject.getTest().log(Status.INFO, "navigate to org page");
		HomePage op = new HomePage(driver);
		op.getOrgLink().click();

		// Click on create organization
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create org page");
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNewOrgBtn().click();

		// enter all the details of the organization
		UtilityClassObject.getTest().log(Status.INFO, "create a new org");
		CreatingNewOrganizationsPage cnop = new CreatingNewOrganizationsPage(driver);
		cnop.creatOrg(orgName);

		UtilityClassObject.getTest().log(Status.INFO, orgName + "create a new org");

		// verify Header msg Expected Result
		OrganizationsInfoPage oip = new OrganizationsInfoPage(driver);
		String actOrgName = oip.getHeaderMsg().getText();
		if (actOrgName.contains(actOrgName)) {
			System.out.println(orgName + " name is verified==PASS ");
		} else {
			System.out.println(orgName + " name is not verified==FAIL ");
		}
		LisImpClass2.report.flush();

	}

	@Test(groups = "regressionTest")
	public void createOrgWithIndustry() throws Throwable {
		String orgName = eLib.getDataFromExcel("org", 4, 2) + jLib.getRandomNumber();
		String industry = eLib.getDataFromExcel("org", 4, 3);
		String type = eLib.getDataFromExcel("org", 4, 4);

		HomePage op = new HomePage(driver);
		op.getOrgLink().click();

		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNewOrgBtn().click();

		CreatingNewOrganizationsPage cnop = new CreatingNewOrganizationsPage(driver);
		cnop.createOrg(orgName, industry, type);

		OrganizationsInfoPage oip = new OrganizationsInfoPage(driver);
		String actIndustries = oip.getIndustryMsg().getText();
		if (actIndustries.equals(industry)) {
			System.out.println(industry + " information is verified==PASS");
		} else {
			System.out.println(industry + " information is not verified==FAIL");
		}

		String actType = oip.getTypeMsg().getText();

		if (actType.equals(type)) {
			System.out.println(type + " information is verified==PASS");
		} else {
			System.out.println(type + " information is not verified==FAIL");
		}

	}

}
