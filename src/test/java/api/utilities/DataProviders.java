package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="Data")
	public String[][] getAllData() throws IOException{
		
		String path = System.getProperty("user.dir") + "/testData/Data.xlsx";
		XLUtility xl = new XLUtility(path);
		
		int rowcount = xl.getRowCount("Sheet1");			//returns the last row index (0-based)
		int colcount = xl.getCellCount("Sheet1", 1);		//gives the column count as method called
		
		String[][] apidata = new String[rowcount][colcount];
		
		/*
		 * i starts from 0 : in index 0: header, then the actual row values start
		 * but while storing in array, needs to start from 0, therefore i-1
		 * j indexing starts from 0 itself
		 * so for j no issue
		 */
		
		for(int i=1; i<=rowcount; i++) {				//start from 1 (skip header row usually)
			for(int j=0; j<colcount; j++) {				//get column count from header row (0th row)
				
				apidata[i-1][j] = xl.getCellData("Sheet1", i, j);
			}
		}
		
		return apidata;
	}
	
	@DataProvider(name="UserNames")
	public String[] getUserNames() throws IOException{
		
		String path = System.getProperty("user.dir") + "/testData/Data.xlsx";
		XLUtility xl = new XLUtility(path);
		
		int rowcount = xl.getRowCount("Sheet1");
		String apidata[] = new String[rowcount];
		
		for(int i=1; i<=rowcount; i++) {
			//fetches column 1 (the second column in Excel, user_name).
			apidata[i-1] = xl.getCellData("Sheet1", i, 1);  
		}
		
		return apidata;
	}
}
