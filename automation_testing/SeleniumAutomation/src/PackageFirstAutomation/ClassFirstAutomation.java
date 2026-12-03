package PackageFirstAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ClassFirstAutomation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		System.setProperty("webdriver.chrome.driver", "E:\\TechMasters\\Selenium Class\\Selenium Web Driver\\Google Chrome\\chromedriver-win64\\chromedriver.exe");
//		WebDriver driver= new ChromeDriver();
				
		System.setProperty("webdriver.firefox.driver", "E:\\TechMasters\\Selenium Class\\Selenium Web Driver\\Mozilla Firefox\\geckodriver-v0.36.0-win-aarch64\\geckodriver.exe");
		WebDriver driver= new FirefoxDriver();
			driver.get("https://testyou.in/Login.aspx");
		
		//		driver.findElement(By.id("ctl00_CPHContainer_txtUserLogin")).sendKeys("karthik321");
		//		driver.findElement(By.name("ctl00$CPHContainer$txtUserLogin")).sendKeys("karthik123");
		//		driver.findElement(By.className("common_textbox")).sendKeys("karthik");
		//		
//			driver.findElement(By.xpath("/html/body/form/div[6]/div[1]/div/div[3]/div/div[2]/div[1]/div[2]/div[2]/div/input")).sendKeys("karthik");
	//			driver.findElement(By.xpath("//input[@name='ctl00$CPHContainer$txtUserLogin']")).sendKeys("Karthik");
	//			driver.findElement(By.cssSelector("#ctl00_CPHContainer_txtUserLogin")).sendKeys("Karthik");
				
	//			driver.findElement(By.linkText("Online Tests")).click();
	//			driver.findElement(By.partialLinkText("Online")).click();
			
			Thread.sleep(5000);
			driver.close();  //quit();
		
	}

}
