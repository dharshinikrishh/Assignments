package seldailyassignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1_Form {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		Thread.sleep(1000);
		driver.manage().window().maximize();
		//get the page
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_d3ff7925-9ebc-4df2-aeb7-4df8fd205090.html");
		Thread.sleep(1000);
		
		//Enter username using ID and enter gsit
		WebElement inputBox1=driver.findElement(By.id("username"));
		inputBox1.sendKeys("gsit");
		
		Thread.sleep(1000);

		//Locate password using NAME and enter gsit@123
		WebElement inputBox2=driver.findElement(By.name("pass"));
		inputBox2.sendKeys("gsit@123");
		Thread.sleep(500);
		
		//Use findElements() and select all colors using a loop
		List<WebElement>checkBox=driver.findElements(By.name("color"));
		for(WebElement s:checkBox)
		{
			s.click();
			Thread.sleep(1000);
		}
		driver.quit();
		


	}

}
