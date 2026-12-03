package seldailyassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Program2_FrameSelectDropDown {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		
		//Launch the HTML page in Chrome.
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("file:///C:/Users/dhars/OneDrive/Desktop/dd/Iframe%20Dropdown%20Practice.html");
		Thread.sleep(1000);
	
		//Locate the iframe using its ID.
		//Switch to the iframe.
		WebElement frame=driver.findElement(By.id("colorFrame"));
		driver.switchTo().frame(frame);
		
		//Locate the dropdown using its ID.
		//Select Green using Selenium's Select class.
		WebElement color=driver.findElement(By.id("colorDropdown"));
		Select colorDropDown=new Select(color);
		colorDropDown.selectByValue("green");
		

		
	}

}
