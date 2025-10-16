package com.crm.framework.generic.fileutility;
    import java.io.FileInputStream;
import java.io.IOException;
	import java.util.Properties;


	public class FileUtility {
		
		public String getDataFrompropertiesFile(String Key) throws IOException  {
			
			FileInputStream fis = new FileInputStream("./CommonData/vtcommondata.properties");
			Properties p = new Properties();
			p.load(fis);
			String data = p.getProperty(Key);
			return data;
			}
		/*public String getDataFromPropertiesFile(String Key1) throws IOException {
			FileInputStream fis = new FileInputStream("./TestData/CommonData.properties");
			Properties p= new Properties();
			p.load(fis);
			String data = p.getProperty(Key1);
			
			
			
			return Key1;
			*/
		}

	



