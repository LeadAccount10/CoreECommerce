package testNGeCommerce;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NewTest1 {
	 WebDriver driver;
	 Properties config;
	 Properties OR;
  @Test
  public void verifywWelcomePage() {
	 
		
		String title=driver.getTitle();
		System.out.println("Title of the webpage:"+title);
		
		Assert.assertEquals(title,"nopCommerce demo store. Login");
		
		driver.findElement(By.xpath(OR.getProperty("Login_Email"))).clear();
		driver.findElement(By.xpath(OR.getProperty("Login_Email"))).sendKeys("admin@yourstore.com");
		
		driver.findElement(By.xpath(OR.getProperty("Login_Password"))).clear();
		driver.findElement(By.xpath(OR.getProperty("Login_Password"))).sendKeys("admin");
		
		driver.findElement(By.xpath(OR.getProperty("User_Login"))).click();
		String text=driver.findElement(By.xpath(OR.getProperty("Welcome_Page"))).getText();
		System.out.println(text);
		
		Assert.assertEquals(text, "Welcome to your store!");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("ajaxBusy")));

		driver.findElement(By.xpath(OR.getProperty("User_Logout"))).click();
  }
  @BeforeClass
  public void beforeClass() throws IOException {
	  FileInputStream fis=new FileInputStream("C:\\Users\\chama\\eclipse-workspace\\com.eCommerceProject\\src\\main\\java\\propertiesFile\\config.properties");
	  config=new Properties();
	  config.load(fis);
	  
	  FileInputStream fis1=new FileInputStream("C:\\Users\\chama\\eclipse-workspace\\com.eCommerceProject\\src\\main\\java\\propertiesFile\\OR.properties");
	  OR=new Properties();
	  OR.load(fis1);
	  	
	  	if(config.getProperty("browser_name").equals("Chrome"))
	  	{
	  		driver=new ChromeDriver();
	  		driver.manage().window().maximize();
	  	}else
	  	{
	  		System.out.println("Failed to launch the Browser ");
	  	}
		driver.get(config.getProperty("base_url"));
		
  }

  @AfterClass
  public void afterClass() {
	  driver.close();
  }

}
