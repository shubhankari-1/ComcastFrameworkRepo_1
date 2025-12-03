package com.comcast.crm.opportunitiestest;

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

public class CreateOpportunitiesWithSalesStage {

	public static void main(String[] args) throws Throwable {
		/*Create Object*/
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtlity wLib = new WebDriverUtlity();
		
		String BROWSER=fLib.getDataFromPropertiesFile("browser");
		String URL=fLib.getDataFromPropertiesFile("url");
		String USERNAME=fLib.getDataFromPropertiesFile("username");
		String PASSWORD=fLib.getDataFromPropertiesFile("password");
		
		//read data from excel
				String orgName=eLib.getDataFromExcel("Opportunities", 4, 2)+jLib.getRandomNumber();
				String opportunityName=eLib.getDataFromExcel("Opportunities", 4, 3);
				String sales_stage=eLib.getDataFromExcel("Opportunities", 4, 4);
				
				WebDriver driver = null;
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
				
				//Step-2:Navigation to organization
				driver.findElement(By.linkText("Organizations")).click();
						//Step-3:Click on create organization
				driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
						//Step-4:enter all the details of the organization
				driver.findElement(By.name("accountname")).sendKeys(orgName);
				driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
				
				//verify Header msg Expected Result
				String headerinfo = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
				if(headerinfo.contains(orgName)) {
					System.out.println(orgName + " header verified==PASS ");
				}else {
					System.out.println(orgName + " header is not verified==FAIL ");
				}
						
				Thread.sleep(2000);
				
				//Navigate to opportunity module
				driver.findElement(By.xpath("(//a[text()='Opportunities'])[1]")).click();
				//click on create on opportunity
				driver.findElement(By.xpath("//img[@title=\"Create Opportunity...\"]")).click();
				//enter all the details of opportunity
				driver.findElement(By.name("potentialname")).sendKeys(opportunityName);
				driver.findElement(By.xpath("//input[@name=\"related_to_display\"]//following-sibling::img")).click();
				
				//switch to child window
				wLib.switchToTabOnURL(driver, "module=Accounts");
				
				driver.findElement(By.name("search_text")).sendKeys(orgName);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
				
				//switch to parent window
				wLib.switchToTabOnURL(driver, "Potentials&action");
				
				WebElement websel1 = driver.findElement(By.name("sales_stage"));
				Select sel=new Select(websel1);
				sel.selectByVisibleText(sales_stage);
				
				driver.findElement(By.name("button")).click();
				
				//verify Header msg Expected Result
				String headerinfo1 = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
				if(headerinfo1.contains(opportunityName)) {
					System.out.println(opportunityName + " Opportunity header verified==PASS ");
				}else {
					System.out.println(opportunityName + " Opportunity header not verified==FAIL ");
				}
				
				//verify sales stage info
				String salesStage = driver.findElement(By.xpath("//span[@id=\"dtlview_Sales Stage\"]")).getText();
				if(salesStage.contains(sales_stage)) {
					System.out.println(sales_stage + " information verified ");
				}else {
					System.out.println(sales_stage + " information not verified ");
				}
				
				//logout
				Actions act=new Actions(driver);
				act.moveToElement(driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"))).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				driver.quit();
	}

}
