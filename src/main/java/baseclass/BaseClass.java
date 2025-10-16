package baseclass;

import java.io.IOException;
import java.sql.SQLException;

import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeSuite;

import com.crm.framework.generic.databaseutility.databaseutility;
import com.crm.framework.generic.fileutility.FileUtility;

public class BaseClass {
	databaseutility db = new databaseutility();
	FileUtility fu = new FileUtility();

	WebDriver driver= null;
	@BeforeSuite()
	public void getConnectWithDB() throws SQLException {
		db.closeDbconnection();
	}
	
	@BeforeClass
	public void launchBrowser() throws IOException {
		 String BROWSER = fu.getDataFrompropertiesFile("Vtbrowser");
		 fu.getDataFrompropertiesFile("Vturl");
	}
}
