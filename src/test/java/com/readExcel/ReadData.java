package com.readExcel;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadData {
	public static String[][] readExcelData() throws Exception {

		DataFormatter formatter = new DataFormatter();
		XSSFWorkbook workbook = new XSSFWorkbook("C:\\Users\\User\\Desktop\\Registerpage.xlsx");

		XSSFSheet sheet = workbook.getSheet("Sheet2");

		int numberOfRows = sheet.getLastRowNum();

		int numberOfColumn = sheet.getRow(0).getLastCellNum();
		String str[][] = new String[numberOfRows][numberOfColumn];

		for (int i = 0; i < numberOfRows; i++) {

			XSSFRow row = sheet.getRow(i + 1);

			for (int j = 0; j < numberOfColumn; j++) {
				str[i][j] = formatter.formatCellValue(row.getCell(j));
			}
		}

		return str;

	}
}