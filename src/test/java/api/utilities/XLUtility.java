package api.utilities;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {
	
	FileInputStream fi;
	XSSFWorkbook workbook;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	String path;

	public XLUtility(String path) {
		this.path = path;
	}
	
	public int getRowCount(String sheetName) throws IOException {
		
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		int rowCount = sheet.getLastRowNum();
		workbook.close();
		fi.close();		
		return rowCount;
		
	}
	
	public int getCellCount(String sheetName, int rownum) throws IOException {
		
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		int cellCount = row.getLastCellNum();			//cell belongs to row
		workbook.close();
		fi.close();
		return cellCount;
		
	}
	
	public String getCellData(String sheetName, int rownum, int colnum) throws IOException {
		
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(colnum);			//cell belongs to row
		
		//DataFormatter is a helper class from Apache POI.
		//job is to convert the cell’s value into a human-readable String
		DataFormatter formatter = new DataFormatter();	
		String data;
		
		try {
			data = formatter.formatCellValue(cell);		//fetches the value of the cell and converts it into a String
		}catch(Exception e) {
			data ="";
		}
		
		workbook.close();
		fi.close();
		return data;
	}
}
