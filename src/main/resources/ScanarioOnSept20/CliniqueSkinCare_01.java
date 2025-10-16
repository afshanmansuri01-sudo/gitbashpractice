package ScanarioOnSept20;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class CliniqueSkinCare_01 {
	@Test
	/*
	 * //Manual Steps
	 * 
	 * 1.Open https://www.clinique.in/
	 * 
	 * 2.Hover → Skincare
	 * 
	 * 3.Capture all dropdown options → write in Excel.
	 * 
	 * 4.Click on Eye care
	 * 
	 * 5.Left filter → under "Benefit", select Hydrating + Depuffing
	 * 
	 * 6.Click on Sort By → select "Price: Low to High"
	 * 
	 * 7.Add first item to cart
	 * 
	 * 8.View Bag → Checkout
	 * 
	 * 9.Assert checkout page → Intentionally fail → Capture screenshot
	 */
	public void cliniqueSkinCareTest() throws InterruptedException, IOException {
		// 1.Open https://www.clinique.in/
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.clinique.in");

		// handling alert
		WebElement acceptbtn = driver.findElement(By.id("onetrust-accept-btn-handler"));
		acceptbtn.click();
		System.out.println("Popup Handled");
		Thread.sleep(2000);
		
		
		// === Signup popup handling ===
		try {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		    // First try: main DOM
		    By popupClose = By.xpath("//div[@class='content-wrapper']/section/button[@id='dismissBtn']");
		    WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(popupClose));
		    closeBtn.click();
		    System.out.println("Signup popup closed (main DOM)");

		} catch (Exception e) {
		    // Not found in main DOM → check all iframes
		    List<WebElement> frames = driver.findElements(By.tagName("iframe"));
		    System.out.println("Total iframes on page: " + frames.size());
		    
		    boolean popupClosed = false;

		    for (int i = 0; i < frames.size(); i++) {
		        driver.switchTo().frame(i);  // switch to each iframe
		        List<WebElement> closeBtns = driver.findElements(By.xpath("//div[@class='content-wrapper']/section/button[@id='dismissBtn']"));
		        
		        if (closeBtns.size() > 0) {
		            closeBtns.get(0).click();
		            System.out.println("Signup popup closed (iframe index " + i + ")");
		            popupClosed = true;
		            driver.switchTo().defaultContent();
		            break;
		        }
		        driver.switchTo().defaultContent();
		    }

		    if (!popupClosed) {
		        System.out.println("Signup popup not found at all → continuing test");
		    }
		}
		
		

		

		// 2.Hover--> Skincare
		WebElement skncr = driver
				.findElement(By.xpath("//a[contains(text(),'Skincare') and @class=\"gnav-desktop-top-level-title\"]"));
		Actions a = new Actions(driver);
		a.moveToElement(skncr).perform();

		// 3.Capture all dropdown options → write in Excel.

		List<WebElement> alloptions = driver
				.findElements(By.xpath("//a[contains(text(),'Moisturizers & Face Creams')]/following-sibling::*"));
		
		for(WebElement options:alloptions) {
		
		System.out.println(options.getText());

	}

		
		//create Excel
		Workbook wb = WorkbookFactory.create(false);
		Sheet sh = wb.createSheet("productname");
		 int rowNum=0;
		 for(WebElement options: alloptions) {
			 String text = options.getText().trim();
			 
			 if(!text.isEmpty()) {
			 Row row = sh.createRow(rowNum++);
			  
			 row.createCell(0).setCellValue(text);}}
			 
			 //write to file
			try (FileOutputStream fos= new FileOutputStream("./TestData/productList.xlsx")) {
			 wb.write(fos);}
			 wb.close();
			 
			 System.out.println("Products written to Excel successfully!");
		 
			
			 //4.Click on Eye care
			 
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			 WebElement eyeCare = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Eye care']")));
			 eyeCare.click();
			 System.out.println("Clicked on Eye Care");

				/* driver.findElement(By.xpath("//a[@title='Eye care']")).click(); */
		
		//click on Benefit
			 WebElement benefitSection = driver.findElement(By.xpath("//span[contains(text(),'Benefit')]"));
			 benefitSection.click();
			 System.out.println("Expanded Benefit filter");
			 
		/*
		 * driver.findElement(By.xpath("//span[contains(text(),'Benefit')]")).click();
		 */
		
		/*
		 * // Select "Hydrating + Depuffing" checkbox WebElement hydratingFilter =
		 * wait.until(ExpectedConditions.elementToBeClickable( By.
		 * xpath("//span[text()='Hydrating + Depuffing']/preceding-sibling::input[@type='checkbox']"
		 * ))); if (!hydratingFilter.isSelected()) { hydratingFilter.click();
		 * System.out.println("Applied filter: Hydrating + Depuffing"); }
		 */
			 
			// 6. Click on "Sort By" → select "Price: Low to High"
			 WebElement sortBy = wait.until(ExpectedConditions.elementToBeClickable(
			         By.xpath("//span[text()='Sort By']")));
			 sortBy.click();
			 System.out.println("Clicked on Sort By");

			 // Select "Price: Low to High"
			 WebElement lowToHigh = wait.until(ExpectedConditions.elementToBeClickable(
			         By.xpath("//a[contains(text(),'Price: Low to High')]")));
			 lowToHigh.click();
			 System.out.println("Selected sort option: Price Low to High");

		
		
}}
