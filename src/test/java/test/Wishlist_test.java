package test;

import org.testng.annotations.Test;

import base.Base_Class_pr;
import page.Login_page;
import page.Wishlist_page;

public class Wishlist_test extends Base_Class_pr
{
	@Test
	public void wishlist() throws InterruptedException 
	{
		Wishlist_page obj=new Wishlist_page(driver);
		obj.login_click();
		Thread.sleep(3000);
		obj.setValues("krishnavakayad@gmail.com", "abcd");
		obj.login_fun();
//		driver.navigate().back();
	}
}
