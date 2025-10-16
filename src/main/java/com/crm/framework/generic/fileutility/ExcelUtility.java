package com.crm.framework.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String  getDataFromExcel(String sheetname,int rownum, int celnum) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("./TestData/VtTestData.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	String data = wb.getSheet(sheetname).getRow(rownum).getCell(celnum).getStringCellValue();
	wb.close();
	return data;
	 
}

public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("./TestData/VtTestData.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	int rowcount =wb.getSheet(sheetName).getLastRowNum();
	wb.close();
	return rowcount;
	}

public void setDatainExcel(String SheetName, int rowNum, int CelNum, String data) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("./TestData/VtTestData.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	
	wb.getSheet(SheetName).getRow(rowNum).createCell(CelNum);
	
	
	FileOutputStream fos = new FileOutputStream("./TestData/VtTestData.xlsx");
	wb.write(fos);
	wb.close();
	
		
}

//======================practice===================//
public String getDataFromExcelFileNew(String sheetname, int rowcount, int cell) throws EncryptedDocumentException, IOException {
FileInputStream fis1 = new FileInputStream("./TestData/Testdata.xlsx");
Workbook wb1 =WorkbookFactory.create(fis1);
org.apache.poi.ss.usermodel.Sheet sh1 = wb1.getSheet("product");
Row row = sh1.getRow(rowcount);
String data = row.getCell(cell).toString();

wb1.close();

return null;


}


public String writeDataBackToExcel(String Sheetname,int rownum,int celnum, String data) throws EncryptedDocumentException, IOException {
	FileInputStream fis2= new FileInputStream("./testdata.xlsx");
	Workbook wb3 = WorkbookFactory.create(fis2);
	org.apache.poi.ss.usermodel.Sheet sh3 = wb3.getSheet(Sheetname);
	Row rownew = sh3.getRow(rownum);
	if (rownew== null) {
		sh3.createRow(rownum);
	}
	
	
	 Cell celnew = rownew.createCell(celnum);
	 
	 celnew.setCellValue(data);
	 return data;
	 
		/*
		 * FileOutputStream fos1 = new FileOutputStream("./testdata.xlsx");
		 * 
		 * wb3.write(fos1); wb3.close(); fis2.close();
		 */
}
public void getRowCount(String sheetname, int rownum) throws EncryptedDocumentException, IOException {
	FileInputStream fis4= new FileInputStream("./testdata.testdata.xlsx");
	Workbook wb4 = WorkbookFactory.create(fis4);
	int rowcount = wb4.getSheet(sheetname).getLastRowNum();
	
	System.out.println("rowcount");
	
	
	
}



}
	
	
	
	
	
	
	
	
	
	
	
	
	
