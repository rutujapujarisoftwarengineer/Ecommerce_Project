package com.ShoppingApp.genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	 public static Object[][] getExcelData() throws IOException {

	        FileInputStream fis = new FileInputStream(
	            System.getProperty("user.dir") +
	            "/TestData/EcommerceProjectRegistrationData1.xlsx");

	        Workbook wb = WorkbookFactory.create(fis);

	        Sheet sh = wb.getSheet("Sheet1");

	        int rows = sh.getLastRowNum();
	        int cols = sh.getRow(0).getLastCellNum();

	        Object[][] data = new Object[rows][cols];

	        DataFormatter formatter = new DataFormatter();

	        for (int i = 1; i <= rows; i++) {
	            Row row = sh.getRow(i);

	            for (int j = 0; j < cols; j++) {
	                data[i - 1][j] = formatter.formatCellValue(row.getCell(j));
	            }
	        }

	        wb.close();
	        fis.close();

	        return data;
	    }
}
