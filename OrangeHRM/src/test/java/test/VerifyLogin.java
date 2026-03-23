package test;



import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utils.ExcelUtils;
import base.Action;
import base.BaseClass;




public class VerifyLogin extends BaseClass {
	

	

	@Test(dataProvider = "loginData")
	public void LoginTest(String username, String Password, String status) {
		
		
		Action act=new Action(driver,prop);

		logger.info("Launching URL");
	    driver.get(prop.getProperty("url"));

	    logger.info("Verifying page title");
	     act.verifyTitle(prop.getProperty("webpageTitle"));
		

	    logger.info("Entering username");
	    act.type("user_name", username);
	    
	    logger.info("Entering password");
	    act.type("Password_name", Password);
	    
	    logger.info("Clicking login button");
	    act.jsClick("submitBtn_xpath");
	    
	    if(status.equalsIgnoreCase("valid")) {
	    Boolean result=act.validateDashboard("dashboard_xpath");
	    Assert.assertTrue(result,"Dashoboard is not displayed for valid scneario");
	    } else if(status.equalsIgnoreCase("invalid")) {
	    	Boolean result=act.validateDashboard("error_xpath");
		    Assert.assertTrue(result,"Error message not displayed for invalid login");
	    }
	   
	    
	   
}
	
	 @DataProvider(name = "loginData")
	    public Object[][] getData() throws Exception {
	        String path = System.getProperty("user.dir") + "/src/test/resources/LoginData.xlsx";
	        return ExcelUtils.getExcelData(path, "LoginCredentials");
	    }
}