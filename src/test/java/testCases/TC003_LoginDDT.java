package testCases;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.fail;

import java.io.IOException;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import utilities.DataProviders;
import utilities.Log;

/* Valid data - login success - test passed - logout
  * Valid data - login failed - test failed
  * 
  *  Invalid data - login success - test failed - logout
  *  Invalid data - login failed - test passed
  * */	

public class TC003_LoginDDT extends BaseClass
 {
	 Logger logger = Log.getLogger();
	 
	 @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, priority = 1, groups = {"DataDriven","Master"}) //need second parameter as dataprovider in diff. class
	 public void verify_loginDDT(String email, String pwd, String expectedresult) throws IOException 
	 {
	    try
	     { 
		   logger.info("Test execution TC003_LoginDDT started");
		   boolean lklogoutPresent = false;
		   
	       //HomePage
	       HomePage objhp = new HomePage(driver);
	       objhp.clickSignupLogin();
	       logger.info("Login process started");
	
  	       LoginPage objlp = new LoginPage(driver);
  	       objlp.setEmail(email);
  	       objlp.setPassword(pwd);
	       objlp.clickLogin();
	       
	       lklogoutPresent = objlp.logoutdisplayed();
           
	       //if expected login data is valid
	       if(expectedresult.equalsIgnoreCase("Valid"))
	       {
	    	   if(lklogoutPresent == true)
	    	   {   
	    		   //logout
	    	       objlp.clickLogout();
	    		   
	    		   assertThat(lklogoutPresent).as("Valid credentials should log in").isTrue();
	    		   logger.info("Login Successfull with Valid Data");
	    	   }
	    	   else
	    	   { 
	    	       assertThat(lklogoutPresent).as("Valid credentials should log in").isTrue();
	    	       logger.info("Login unSuccessfull with Valid Data");
	    	   }
	       }
	       //if expected login data is Invalid
	       if(expectedresult.equalsIgnoreCase("Invalid"))
	       {
	    	   if(lklogoutPresent == true)
	    	   {   
	    		   //logout
	    	       objlp.clickLogout();
	    		   
	    		   assertThat(lklogoutPresent).as("Invalid credentials should not log in").isFalse();
	    		   logger.info("Login Successfull but data is Invalid");
	    	   }
	    	   else
	    	   { 
	    	       assertThat(lklogoutPresent).as("Invalid credentials should not log in").isFalse();
	    	       logger.info("Login unSuccessfull as data is Invalid");
	    	   }
	       }
	      }
         catch(Exception e)
          {
	        	fail("Data-driven login test failed", e);
          }
	      
	    logger.info("Execution of TC003_LoginDDT test case is completed");
	       
      }
	 
}
