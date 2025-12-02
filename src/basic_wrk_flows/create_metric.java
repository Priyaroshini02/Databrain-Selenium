package basic_wrk_flows;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class create_metric {
	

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
		
		Thread.sleep(5000);
		
		//create dashBoard button
		driver.findElement(By.xpath("//button[@data-testid='create-dashboard-btn']")).click();
		
		//dashBoard name
		driver.findElement(By.xpath("//input[@name='dashboardName']")).sendKeys("QAQA NEW DASHBOARD");
		
		//dashBoard id
		driver.findElement(By.xpath("//input[@name='dashboardId']")).sendKeys("QAQA DASHBOARD ID");
		
		//save button
		driver.findElement(By.xpath("//button[@id='save-btn']")).click();
		
		Thread.sleep(5000);
		
		//create metric button
		driver.findElement(By.xpath("(//button[@id='metric-btn'])[2]")).click();
		
		//table selection
		driver.findElement(By.xpath("//button[@data-testid='coffees']")).click();
		
		//drag and drop
		
		Actions action = new Actions(driver);

		WebElement source1 = driver.findElement(By.xpath("(//span[@class='dbn-flex dbn-items-center dbn-flex-grow dbn-overflow-hidden'])[2]"));
		WebElement target1 = driver.findElement(By.xpath("//div[@id='droppable-dimensions']"));
		
		action.dragAndDrop(source1, target1).perform();

		WebElement source2 = driver.findElement(By.xpath("//div[@id='draggable-price']"));
		WebElement target2 = driver.findElement(By.xpath("//div[@id='droppable-metric']"));
		
		action.dragAndDrop(source2, target2).perform();
		
		//aggregate dropDown
		driver.findElement(By.xpath("(//div[@class='dbn-flex dbn-items-center'])[2]")).click();
		
		//aggregate selection
		driver.findElement(By.xpath("//span[text()='AVG']")).click();
		
		Thread.sleep(4000);
		driver.findElement(By.xpath("//button[@id='save-to-dashboard-btn']")).click();
		
		//metric saving
		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("QAQA NEW METRIC");
		
		driver.findElement(By.xpath("//button[@id='save-btn']")).click();
		
	}


}
