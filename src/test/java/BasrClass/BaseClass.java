package BasrClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
	public static WebDriver sdriver;
	 @BeforeSuite
	 public void beforeSiute() {
		 System.out.println("Execute before siute");
	 }
	 
	 @BeforeMethod
	 public void launchingBrowser() {
		 sdriver= new ChromeDriver();
		 sdriver.manage().window().maximize();}
	 
		@AfterMethod
		public void closeTheBrowser() {
			if(sdriver!=null) {
				sdriver.quit();
			}}
		
			@AfterSuite
			public void afterSuite() {
				System.out.println("Execute after suite");
				
			
		}
		 
	 

}
