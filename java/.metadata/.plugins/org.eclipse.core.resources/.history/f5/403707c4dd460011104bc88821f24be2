package Package.demo.guru99.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Classdemoguru99 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "E:\\TechMasters\\Selenium Class\\Selenium Web Driver\\Google Chrome\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
			driver.get("https://demo.guru99.com/test/newtours/register.php");
			driver.manage().window().maximize();
		
//			 Contact Information
				driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Alex");
				driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("Peter");
				driver.findElement(By.xpath("//input[@name='phone']")).sendKeys("9874561230");
				driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("alexp@yopmail.com");
				
//			 Mailing Information
				driver.findElement(By.xpath("//input[@name='address1']")).sendKeys("Abc Test address, Apt1");
				driver.findElement(By.xpath("//input[@name='city']")).sendKeys("Texas");
				driver.findElement(By.xpath("//input[@name='state']")).sendKeys("Galveston County");
				driver.findElement(By.xpath("//input[@name='postalCode']")).sendKeys("75001");
				
//			User Information
				driver.findElement(By.xpath("//input[@name='email']")).sendKeys("AlexP");
				driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Password@123");
				driver.findElement(By.xpath("//input[@name='confirmPassword']")).sendKeys("Password@123");
				
//			Submit
				
				driver.findElement(By.xpath("//input[@name='submit']")).click();
				
//			Exit
				Thread.sleep(8000);
			//	driver.close();
				
				
	}

}
