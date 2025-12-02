package basic_wrk_flows;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class login_using_username_pwd {
		public static void main (String[] args)
		{
			// creating object for chrome's driver to open chrome's browser
			ChromeDriver driver = new ChromeDriver();
			
			// To maximize the chrome's window
			driver.manage().window().maximize();
		
			// Getting address of the particular URl	
			driver.get("https://uat.usedatabrain.com/users/sign-in");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			// email/pwd
			
			driver.findElement(By.xpath("//div[@class='_inputContainer_lpfkf_67   ']/input")).sendKeys("priya@usedatabrain.com");
			
			driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[2]")).click();	
			
			driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[2]")).sendKeys("Priya@db123");

			driver.findElement(By.xpath("(//div[@class='_fitContainer_hy292_62 undefined']/button)[1]")).click();	

		}

	}


