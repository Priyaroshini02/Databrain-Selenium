package basic_wrk_flows;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class create_dashboard {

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
		
		//create workspace button
		driver.findElement(By.xpath("//button[@id='create-workspace-btn']")).click();
		
		//workspace name
		driver.findElement(By.xpath("//input[@placeholder='Enter workspace name']")).sendKeys("QAQA NEW WORKSPACE");
		
		//select dataConnection dropDown
		driver.findElement(By.xpath("//div[@id='select-data-connection-selected']")).click();
		driver.findElement(By.xpath("//span[text()='Data Source']")).click();
		
		//select dataSource dropDown
		driver.findElement(By.xpath("//div[@id='select-datasource-selected']")).click();
		driver.findElement(By.xpath("//span[text()='Demo Datasource']")).click();
		
		//save button
		driver.findElement(By.xpath("//button[@id='save-btn']")).click();
		
		//create dashBoard button
		driver.findElement(By.xpath("//button[@data-testid='create-dashboard-btn']")).click();
		
		//dashBoard name
		driver.findElement(By.xpath("//input[@name='dashboardName']")).sendKeys("QAQA NEW DASHBOARD");
		
		//dashBoard id
		driver.findElement(By.xpath("//input[@name='dashboardId']")).sendKeys("QAQA NEW DASHBOARD ID");
		
		//save button
		driver.findElement(By.xpath("//button[@id='save-btn']")).click();
		
		
	}

}
