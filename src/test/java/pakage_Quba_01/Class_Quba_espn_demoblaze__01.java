package pakage_Quba_01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Class_Quba_espn_demoblaze__01 {

	
	@Test
	public void Mollik () throws InterruptedException{
		
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		
		//-2)create webDriver object
		   WebDriver driver= new ChromeDriver();
		
		 //-3)use get()method to open a website
		   
		   //driver.get("https://www.espncricinfo.com");
		   //driver.close();   

            driver.get("https://www.demoblaze.com/");
              driver.manage().window().maximize();
	
              
             driver.findElement(By.id("login2")).click();
          	Thread.sleep(5000);
          	driver.findElement(By.id("loginusername")).sendKeys("rahimkhan123");
          	Thread.sleep(5000);
          	driver.findElement(By.id("loginpassword")).sendKeys("rahimkhan@");
          	driver.findElement(By.xpath("//button[@onclick=\"logIn()\"]")).click();
	
          	//Thread.sleep(5000);
        	//driver.findElement(By.id("logout2")).click();
	
	}
}
