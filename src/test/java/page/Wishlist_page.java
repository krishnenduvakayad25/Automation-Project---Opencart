package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wishlist_page 
{
	WebDriver driver;
	WebDriverWait wait;

	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a/span[1]") WebElement drop;
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a") WebElement log_opt;
	@FindBy(name="email") WebElement user_mail;
	@FindBy(name="password") WebElement user_pswd;
	@FindBy(xpath="//*[@id=\"content\"]/div/div[2]/div/form/input") WebElement log_btn;
	By home_icon = By.xpath("//i[contains(@class,'fa-home')]");
    By wish_icon = By.xpath("//*[@id='content']/div[2]/div[1]/div/div[3]/button[2]");
    By wish_nav  = By.xpath("//*[@id='wishlist-total']/i");
	
	
	
	public Wishlist_page(WebDriver driver)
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
	
	public void setValues(String mail_user, String pswd_user)
	{
	    user_mail.sendKeys(mail_user);
	    user_pswd.sendKeys(pswd_user);
	}
	
	public void login_fun()
	{
		log_btn.click();
	        wait.until(ExpectedConditions.elementToBeClickable(home_icon)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(wish_icon)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(wish_nav)).click();
		
		
	}
}
