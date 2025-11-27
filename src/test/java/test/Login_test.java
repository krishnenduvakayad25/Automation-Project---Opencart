package test;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.Base_Class_pr;
import page.Login_page;
import utilities.ExcelUtils;

public class Login_test extends Base_Class_pr
{@DataProvider(name = "loginData")
	public Object[][] getData() throws Exception
	{
	    String excelPath = "C:\\Users\\krish\\Desktop\\opencart_login.xlsx"; 
	    return ExcelUtils.getData(excelPath, "Sheet1");
	}
@Test(dataProvider = "loginData")
	public void login_fun(String mail_user, String pswd_user) throws Exception
	{
	    Login_page obj = new Login_page(driver);
	
	    obj.log_click();
	    Thread.sleep(3000);
	
	    obj.setValues(mail_user, pswd_user);
	    obj.login();
	}
	
}
