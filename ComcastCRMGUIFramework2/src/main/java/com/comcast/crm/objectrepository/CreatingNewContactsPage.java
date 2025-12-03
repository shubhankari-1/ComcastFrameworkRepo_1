package com.comcast.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtlity;

public class CreatingNewContactsPage extends WebDriverUtlity{

	WebDriver driver;
	public CreatingNewContactsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	
	@FindBy(name = "lastname")
	private WebElement contactName;
	
	@FindBy(name = "accountname")
	private WebElement orgNameEdt;
	
	@FindBy(xpath = "(//img[@title=\"Select\"])[1]")
	private WebElement orgbtn1;
	
	@FindBy(id="search_txt")
	private WebElement searchtxt;
	
	@FindBy(name="search")
	private WebElement searchbtn;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(name = "support_start_date")
	private WebElement startDate;
	
	@FindBy(name="support_end_date")
	private WebElement endDate;
	
	@FindBy(xpath = "//img[@title=\"Create Contact...\"]")
	private WebElement orgBtn;
	
	public WebElement getContactName() {
		return contactName;
	}
	
	
	
	
	public WebElement getOrgbtn1() {
		return orgbtn1;
	}




	public WebElement getSearchtxt() {
		return searchtxt;
	}




	public WebElement getSearchbtn() {
		return searchbtn;
	}




	public WebElement getOrgNameEdt() {
		return orgNameEdt;
	}




	public WebElement getOrgBtn() {
		return orgBtn;
	}




	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getStartDate() {
		return startDate;
	}




	public WebElement getEndDate() {
		return endDate;
	}


	public void creatContact(String lastName) {
		contactName.sendKeys(lastName);
		saveBtn.click();
	}
	
	public void createContactWithSupportDate(String lastName,String StartDate,String EndDate) {
		contactName.sendKeys(lastName);
		startDate.sendKeys(StartDate);
		endDate.sendKeys(EndDate);
		saveBtn.click();
	}
	public void createContactWithOrg(String contactlastName) {
		contactName.sendKeys(contactlastName);
		orgBtn.click();
		switchToTabOnURL(driver, "module=Accounts");
		
		switchToTabOnURL(driver, "Contacts&action");
		saveBtn.click();
		
		
	}
	

}
