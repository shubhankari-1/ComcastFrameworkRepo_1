package practice.test;
/**
 * test class for contact module
 * @author Shubhankari Dash
 * 
 */

import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepository.LoginPage;

public class SearchContactTest extends BaseClass{
	/**
	 * Scenario : login()==> naviagteContact==>createContact()==>verify 
	 */
	
	@Test
	public void searchcontactTest() {
		
	/*step-1 : login to app*/	
	 LoginPage lp=new LoginPage(driver);
	 lp.logintoApp("url", "username", "password");
	}

}
