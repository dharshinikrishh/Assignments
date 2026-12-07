package seldailyassignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program3_AlertHandling {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("file:///C:/Users/dhars/OneDrive/Desktop/dd/Selenium%20Alert%20Practice.html");

		//Student assignment
		//1. Locate the first button using By.id(), click it, retrieve the alert text and accept the alert.
		
		driver.findElement(By.id("simpleAlert")).click();
		Thread.sleep(2000);
		Alert simpleAlert=driver.switchTo().alert();
		System.out.println(simpleAlert.getText());
		simpleAlert.accept();
		
		//2. Locate the second button using By.name(), click it, retrieve the alert text and dismiss the alert.
		driver.findElement(By.name("confirmAlert")).click();
		Thread.sleep(2000);
		Alert confirmAlert=driver.switchTo().alert();
		System.out.println(confirmAlert.getText());
		confirmAlert.dismiss();
		
		//3. Locate the third button using By.tagName(), click it, enter your name in the prompt box and accept it.
		driver.findElements(By.tagName("button")).get(2).click();
		Thread.sleep(2000);
		Alert promptAlert=driver.switchTo().alert();
		System.out.println(promptAlert.getText());
		promptAlert.sendKeys("Dharshu");
		promptAlert.accept();
		
		//4. Verify the result displayed on the webpage.
		String resultText=driver.findElement(By.id("result")).getText();
		System.out.println(resultText);
		Thread.sleep(1000);
		if(resultText.contains("Dharshu")) {
			System.out.println("Result is verified : "+resultText);
		}
		else
		{
			System.out.println("Result is not verifided :"+resultText);
		}
	}

}
