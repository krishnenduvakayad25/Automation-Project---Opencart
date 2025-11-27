package test;

import java.io.IOException;

import org.testng.annotations.Test;

import base.Base_Class_pr;
import page.Register_page;

public class Register_test extends Base_Class_pr
{
	@Test
	public void registration() throws IOException
	{
		Register_page obj=new Register_page(driver);
		obj.reg_click();
		obj.setValues("Krish", "V", "krishnavakayad@gmail.com", "9056789009", "abcd");
		obj.register();
		
		
	}
}
