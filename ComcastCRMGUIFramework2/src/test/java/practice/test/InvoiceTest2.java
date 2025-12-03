package practice.test;

import org.testng.Assert;
import org.testng.annotations.Test;


public class InvoiceTest2 {
	
	@Test(retryAnalyzer =  com.comcast.crm.listenerutility.RetryListenerImp.class)
	public void createInvoiceTest() {
		System.out.println("execute createInvoiceTest");
		Assert.assertEquals("", "Login");
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");
	}
	

}
