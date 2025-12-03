package com.comcast.crm.leadtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtlity;

public class CreateLeadWithIndustry {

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
			
			//read data from excel
			String cName=eLib.getDataFromExcel("Lead", 1, 2);
			String lName=eLib.getDataFromExcel("Lead", 1, 3);
			String iName=eLib.getDataFromExcel("Lead", 1, 4);
			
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
			driver.findElement(By.name("user_name")).sendKeys(USERNAME);
			driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
			
			//Navigate to Lead
			driver.findElement(By.xpath("(//a[text()='Leads'])[1]")).click();
			//click on create lead
			driver.findElement(By.xpath("//img[@title=\"Create Lead...\"]")).click();
			//Enter all the details of the leads
			driver.findElement(By.name("lastname")).sendKeys(lName);
			driver.findElement(By.name("company")).sendKeys(cName);
			WebElement webSel1 = driver.findElement(By.name("industry"));
			Select sel=new Select(webSel1);
			sel.selectByVisibleText(iName);
			driver.findElement(By.name("button")).click();
			
			//verify header msg
			String headerinfo1 = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
			if (headerinfo1.contains(lName)) {
				System.out.println(lName + " header verified ");
			} else {
				System.out.println(lName + " header not verified ");
			}
			
			//verify info industry msg
			String industry = driver.findElement(By.id("dtlview_Industry")).getText();
			if (industry.contains(iName)) {
				System.out.println(iName + " information verified ");
			} else {
				System.out.println(iName + " information not verified ");
			}
			
			//logout
			Actions act=new Actions(driver);
			act.moveToElement(driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"))).perform();
			driver.findElement(By.linkText("Sign Out")).click();
			driver.quit();

	}

}
