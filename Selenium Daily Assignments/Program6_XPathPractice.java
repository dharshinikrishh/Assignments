package seldailyassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program6_XPathPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("file:///C:/Users/dhars/OneDrive/Desktop/dd/XPath%20Practice%20Page.html");
		Thread.sleep(2000);
		
		//1. reach rahul sharma using text
		driver.findElement(By.xpath("//*[text()='Rahul Sharma']"));
		
		//2. reach 79999 using class
		driver.findElement(By.xpath("(//p[@class='price'])[1]"));
		
		//3. reach laptop using text and startswith
		driver.findElement(By.xpath("//h3[starts-with(text(),'Lap')]"));
		
		//4. reach java from there go to table tag
		driver.findElement(By.xpath("//*[text()='Java']/ancestor::table"));
		
		//5. go to label i agree to terms using text() and contains
		driver.findElement(By.xpath("//label[contains(text(),'agree to')]"));

	}

}
