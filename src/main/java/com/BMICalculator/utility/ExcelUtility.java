package com.BMICalculator.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtility {

	public static Object[][] readExcelDataByTestType(String filePath, String sheetName, String testTypeFilter) throws IOException {
	    FileInputStream fis = new FileInputStream(filePath);
	    Workbook workbook = new XSSFWorkbook(fis);
	    Sheet sheet = workbook.getSheet(sheetName);

	    int colCount = sheet.getRow(0).getLastCellNum();
	    List<Object[]> filteredRows = new ArrayList<>();

	    for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
	        Row row = sheet.getRow(i);
	        if (row == null) continue;

	        Cell testTypeCell = row.getCell(4); // TestType column
	        String testType = (testTypeCell == null) ? "" : testTypeCell.toString().trim();

	        if (testType.equalsIgnoreCase(testTypeFilter)) {
	            Object[] rowData = new Object[colCount];
	            for (int j = 0; j < colCount; j++) {
	                Cell cell = row.getCell(j);
	                rowData[j] = (cell == null) ? "" : cell.toString();
	            }
	            filteredRows.add(rowData);
	        }
	    }

	    workbook.close();
	    fis.close();

	    Object[][] result = new Object[filteredRows.size()][colCount];
	    for (int i = 0; i < filteredRows.size(); i++) {
	        result[i] = filteredRows.get(i);
	    }

	    return result;
	}
}