package com.comcast.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsInfoPage {
	
	WebDriver driver;
	public ContactsInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	@FindBy(xpath = "//span[@class=\"dvHeaderText\"]")
	private WebElement headerMsg;
	
	@FindBy(id="dtlview_Mobile")
	private WebElement phonemsg;
	
	public WebElement getHeaderMsg() {
		return headerMsg;
	}

	public WebElement getPhonemsg() {
		return phonemsg;
	}
	

}
