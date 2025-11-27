package page;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page 
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a") WebElement drop;
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a") WebElement log_opt;
	@FindBy(name="email") WebElement user_mail;
	@FindBy(name="password") WebElement user_pswd;
	@FindBy(xpath="//*[@id=\"content\"]/div/div[2]/div/form/input") WebElement log_btn;
	@FindBy(xpath="//*[@id=\"account-account\"]/ul/li[1]/a/i") WebElement home;
	
	
	public Login_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void log_click()
	{
		drop.click();
		log_opt.click();
	}
	
	
	public void setValues(String mail_user, String pswd_user)
	{
		user_mail.clear();
	    user_mail.sendKeys(mail_user);

	    user_pswd.clear();
	    user_pswd.sendKeys(pswd_user);
	}
	
	
	public void login()
	{
		log_btn.click();
		home.click();
	}
}
