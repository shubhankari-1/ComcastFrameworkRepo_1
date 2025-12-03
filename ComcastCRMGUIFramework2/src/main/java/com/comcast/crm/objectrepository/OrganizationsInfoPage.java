package com.comcast.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsInfoPage {
	
	WebDriver driver;
	public OrganizationsInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
		
	
	@FindBy(xpath = "//span[@class=\"dvHeaderText\"]")
	private WebElement headerMsg;
	
	@FindBy(id = "dtlview_Industry")
	private WebElement industryMsg;
	
	@FindBy(id = "dtlview_Type")
	private WebElement typeMsg;
	
	@FindBy(id = "dtlview_Phone")
	private WebElement phoneMsg;
	
	public WebElement getHeaderMsg() {
		return headerMsg;
	}

	public WebElement getIndustryMsg() {
		return industryMsg;
	}

	public WebElement getTypeMsg() {
		return typeMsg;
	}

	public WebElement getPhoneMsg() {
		return phoneMsg;
	}
	
	
}
