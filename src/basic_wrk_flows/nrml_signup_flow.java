package basic_wrk_flows;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class nrml_signup_flow {

	public static void main (String[] args)
	{
		// creating object for chrome's driver to open chrome's browser
		ChromeDriver driver = new ChromeDriver();
		
		// To maximize the chrome's window
		driver.manage().window().maximize();
	
		// Getting address of the particular URl	
		driver.get("https://uat.usedatabrain.com/users/sign-up");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// email	
		driver.findElement(By.xpath("//div[@class='_inputContainer_lpfkf_67   ']/input")).sendKeys("priya@usedatabrain.com");
		driver.findElement(By.xpath("//button[@id='continue-btn']")).click();	
		
		//companyName
		driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   '])[3]")).click();	
	    driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[3]")).clear();
	    driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[3]")).sendKeys("qaqa");
	    
	    //pwd
		driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[4]")).click();
	    driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[4]")).sendKeys("Priya@db123");	
	    
	    // createAccButton
	    driver.findElement(By.xpath("//button[@id='create-account-btn']")).click();       
	}

}
