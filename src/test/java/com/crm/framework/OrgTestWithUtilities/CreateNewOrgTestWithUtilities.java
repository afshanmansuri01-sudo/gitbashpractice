package com.crm.framework.OrgTestWithUtilities;

import java.io.IOException;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.crm.framework.generic.WebDriverutility.JavaUtility;
import com.crm.framework.generic.fileutility.ExcelUtility;
import com.crm.framework.generic.fileutility.FileUtility;

public class CreateNewOrgTestWithUtilities {
	public static void main(String [] orgs) throws IOException{
	
	//create object of all utilities 
	FileUtility flib= new FileUtility();
	 ExcelUtility elib= new ExcelUtility();
	 JavaUtility jlib= new JavaUtility();
	 
	 
	 
	String VTBROWSER = flib.getDataFrompropertiesFile("Vtbrowser");
	String VTURL = flib.getDataFrompropertiesFile("Vturl");
	String VTUSERNAME = flib.getDataFrompropertiesFile("Vtusername");
	String VTPASSWORD = flib.getDataFrompropertiesFile("Vtpassword");
	
	WebDriver driver = null;
	if(VTBROWSER.equalsIgnoreCase("chrome") ) {
		driver= new ChromeDriver();}
		
	else if(VTBROWSER.equalsIgnoreCase("firefox") ) {
			driver= new FirefoxDriver();}
			
	else if(VTBROWSER.equalsIgnoreCase("EDGE") ) {
				driver= new EdgeDriver();}
				
	else { driver= new ChromeDriver();}
					
					driver.get(VTURL);
					driver.findElement(By.name("user_name")).sendKeys(VTUSERNAME);
					driver.findElement(By.name("user_password")).sendKeys( VTPASSWORD );
					driver.findElement(By.id("submitButton")).click();
					// Switch to Alert
					try {
						org.openqa.selenium.Alert alert = driver.switchTo().alert();
						System.out.println(alert.getText()); // Just to check the popup message
						alert.accept(); // Clicks OK
					} catch (Exception e) {
						System.out.println("No alert present after login.");
					}
					
					/* // generate random number 
					Random random= new Random();
					int randomint= random.nextInt(1000);*/
					
					
					//read data from excel file in order to create new organization
					String orgname = elib.getDataFromExcel("Sheet1",10,2)+jlib.getRandomNumber();
					
					  String phonenumber = elib.getDataFromExcel("Sheet1", 10, 3); //String phonenu
					 
					 
					 driver.findElement(By.linkText("Organizations")).click();
					 driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
					 
					 
					 driver.findElement(By.name("accountname")).sendKeys(orgname);
					 driver.findElement(By.name("phone")).sendKeys(phonenumber);
					 driver.findElement(By.name("button")).click();
					 
					
					
	}}
	//need to practice on contact nu in string conversiton
	
		

