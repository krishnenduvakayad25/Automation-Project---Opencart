package page;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Register_page
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a") WebElement drop;
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]/a") WebElement reg;
	@FindBy(name="firstname") WebElement fst_name;
	@FindBy(name="lastname") WebElement lst_name;
	@FindBy(name="email") WebElement email;
	@FindBy(name="telephone") WebElement tele;
	@FindBy(name="password") WebElement pass;
	@FindBy(name="confirm") WebElement conf_pass;
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div/input[1]") WebElement check;
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div/input[2]") WebElement con_btn;
	@FindBy(xpath="//*[@id=\"content\"]/div/div/a") WebElement cont;
	@FindBy(xpath="//*[@id=\"logo\"]/a/img") WebElement logo;
	
	public Register_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void reg_click()
	{
		drop.click();
		reg.click();
	}
	
	public void setValues(String first_n,String last_n,String mail, String phone,String pswd)
	{
		fst_name.sendKeys(first_n);
		lst_name.sendKeys(last_n);
		email.sendKeys(mail);
		tele.sendKeys(phone);
		pass.sendKeys(pswd);
		conf_pass.sendKeys(pswd);
	}
	
	public void register()
	{
		check.click();
		con_btn.click();
		cont.click();
		logo.click();
	}
	
	
}

