package PackageLoginbyName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassLoginbyName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "E:\\TechMasters\\Selenium Class\\Selenium Web Driver\\Google Chrome\\chromedriver-win64\\chromedriver.exe");
			WebDriver driver= new ChromeDriver();
		
			driver.get("https://testyou.in/Login.aspx");
			
			
			driver.findElement(By.name("ctl00$CPHContainer$txtUserLogin")).sendKeys("karthik321");
			driver.findElement(By.name("ctl00$CPHContainer$txtPassword")).sendKeys("karthik123");
			driver.findElement(By.name("ctl00$CPHContainer$btnLoginn")).click();
			
			driver.close();

	}

}
