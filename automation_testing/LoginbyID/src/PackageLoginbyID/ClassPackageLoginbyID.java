package PackageLoginbyID;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassPackageLoginbyID {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "E:\\TechMasters\\Selenium Class\\Selenium Web Driver\\Google Chrome\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
	
		driver.get("https://testyou.in/Login.aspx");
		
		
		driver.findElement(By.id("ctl00_CPHContainer_txtUserLogin")).sendKeys("karthik321");
		driver.findElement(By.id("ctl00_CPHContainer_txtPassword")).sendKeys("karthik123");
		driver.findElement(By.id("ctl00_CPHContainer_btnLoginn")).click();
		
		driver.close();
	}

}
