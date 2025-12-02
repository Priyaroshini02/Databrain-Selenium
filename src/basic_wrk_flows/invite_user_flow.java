package basic_wrk_flows;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class invite_user_flow {
	
	public static void main (String[] args) throws InterruptedException
	{
		// creating object for chrome's driver to open chrome's browser
		ChromeDriver driver = new ChromeDriver();
		
		// To maximize the chrome's window
		driver.manage().window().maximize();
		
		// getting appUrl
		driver.get("https://uat.usedatabrain.com/users/sign-in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		// login
		driver.findElement(By.xpath("//div[@class='_inputContainer_lpfkf_67   ']/input")).sendKeys("priya@usedatabrain.com");
		
		driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[2]")).click();	
		
		driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[2]")).sendKeys("Priya@db123");

		driver.findElement(By.xpath("(//div[@class='_fitContainer_hy292_62 undefined']/button)[1]")).click();
		
		Thread.sleep(10000);

        //invite button
		driver.findElement(By.xpath("(//div[@class='_buttonContainer_hy292_54 undefined']/button)[12]")).click();		
		
		//first name
		driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[1]")).click();	
	    driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[1]")).sendKeys("Priyaroshini");
	    
	    
	    //last name
	    driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[2]")).click();
	    driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[2]")).sendKeys("Raghavan");	
	    
	    //email
	    driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[3]")).click();
	    driver.findElement(By.xpath("(//div[@class='_inputContainer_lpfkf_67   ']/input)[3]")).sendKeys("priya+35@usedatabrain.com");
	    
	    //add role button
	    driver.findElement(By.xpath("(//div[@class='_fitContainer_hy292_62 undefined'])[4]")).click();
	    
	    //role dropDown 
	    driver.findElement(By.xpath("//div[@class='_floatingValueWrapper_1v19e_49']")).click();
	    
	    //dropDown option
	    driver.findElement(By.xpath("//span[text()='Developer']")).click();
	    
	    //applyOn dropDown
	    driver.findElement(By.xpath("//div[@id='apply-on-selected']")).click();
	    
	    //dropDown option
	    driver.findElement(By.xpath("//span[text()='Specific Workspaces']")).click();
	    
	    //workspace dropDown
	    driver.findElement(By.xpath("//div[@data-testid='workspaces-multidropdown']")).click();
	    
	    //dropDown option
	    driver.findElement(By.xpath("//span[text()='Demo Workspace']")).click();
	    
	    //invite button in panel
	    driver.findElement(By.xpath("//button[@id='invite-btn']")).click();
	}
}
