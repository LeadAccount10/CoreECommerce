package eCommerceProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginTest {
	
	void loginProgram()
	{
	WebDriver driver=new FirefoxDriver();
	driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
	
	String title=driver.getTitle();
	System.out.println("Title of the webpage:"+title);
	
	if(title.equals("nopCommerce demo store. Login"))
	{
		System.out.println("Title verified successfully");
	}
	else
	{
		System.out.println("Title not verified successfully");
	}
	
	driver.findElement(By.id("Email")).clear();
	driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com");
	
	driver.findElement(By.id("Password")).clear();
	driver.findElement(By.id("Password")).sendKeys("admin");
	
	driver.findElement(By.xpath("/html/body/div[6]/div/div/div/div/div[2]/div[1]/div/form/div[3]/button")).click();
	String text=driver.findElement(By.xpath("/html/body/div[3]/div[1]/section/div/div/div/div/div[1]/div/div/div[2]/div[1]/div/h4")).getText();
	System.out.println(text);
	if(text.equals("Welcome to your store!"))
	{
		System.out.println("Welcome page verified successfully");
	}else
	{
		System.out.println("Welcome page not verified successfully");
	}

	// 1. Define the maximum wait time (e.g., 10 seconds)
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	// 2. Wait until the element with id="ajaxBusy" is invisible
	// Use visibilityOfElementLocated or invisibilityOfElementLocated
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("ajaxBusy")));

	// 3. Now that the loading overlay is gone, click the Logout linky
	
	driver.findElement(By.xpath("/html/body/div[3]/nav/div/ul/li[3]/a")).click();
	driver.close();
	}

	public static void main(String[] args) {
		
		LoginTest login=new LoginTest();
		login.loginProgram();
		

	}

}

