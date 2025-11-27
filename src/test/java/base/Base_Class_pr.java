package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class Base_Class_pr 
{

	public static WebDriver driver;
	@BeforeTest
	
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://awesomeqa.com/ui/index.php?route=common/home");
		driver.manage().window().maximize();
	}
	
}
