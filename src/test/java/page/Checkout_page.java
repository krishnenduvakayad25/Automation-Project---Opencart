package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout_page 
{
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a/span[1]") WebElement drop;
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a") WebElement log_opt;
	@FindBy(name="email") WebElement user_mail;
	@FindBy(name="password") WebElement user_pswd;
	@FindBy(xpath="//*[@id=\"content\"]/div/div[2]/div/form/input") WebElement log_btn;
	By home_icon = By.xpath("//i[contains(@class,'fa-home')]");
	@FindBy(xpath="//*[@id=\"content\"]/div[2]/div[1]/div/div[3]/button[1]/span") WebElement product;
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[4]/a/span") WebElement cart;
	@FindBy(xpath="//*[@id=\"content\"]/div[3]/div[2]/a") WebElement checkout;
	@FindBy(name="firstname") WebElement fst_name;
	@FindBy(name="lastname") WebElement lst_name;
	@FindBy(name="company") WebElement cmpy;
	@FindBy(name="address_1") WebElement add1;
	@FindBy(name="address_2") WebElement add2;
	@FindBy(name="city") WebElement city;
	@FindBy(name="postcode") WebElement code;
	@FindBy(xpath="//*[@id=\"input-payment-country\"]") WebElement country_drop;
	@FindBy(xpath="//*[@id=\"input-payment-zone\"]") WebElement state_drop;
	@FindBy(xpath="//*[@id=\"button-payment-address\"]") WebElement cont_btn;
	

	public Checkout_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void login_click()
	{
		drop.click();
		log_opt.click();

	}
	
	public void login_fun()
	{
		log_btn.click();
	        wait.until(ExpectedConditions.elementToBeClickable(home_icon)).click();
	}
	
	public void setValues(String mail_user, String pswd_user, String first_name, String last_name, String company_name, String addr1, String addr2, String city_n, String post_code)
	{
	    user_mail.sendKeys(mail_user);
	    user_pswd.sendKeys(pswd_user);
	    fst_name.sendKeys(first_name);
	    lst_name.sendKeys(last_name);
	    cmpy.sendKeys(company_name);
	    add1.sendKeys(addr1);
	    add2.sendKeys(addr2);
	    city.sendKeys(city_n);
	    code.sendKeys(post_code);
	}
	
	public void select_count()
	{
		Select se=new Select(country_drop);
		se.selectByVisibleText("Australia");
	}
	
	public void select_state()
	{
		Select se=new Select(state_drop);
		se.selectByVisibleText("Denbighshire");
	}
	
	public void cont()
	{
		cont_btn.click();
	}
	
	
	
	
}
