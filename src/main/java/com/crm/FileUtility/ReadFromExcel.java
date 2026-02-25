package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {

	public static String single(String sheet, int row, int colom) throws EncryptedDocumentException, IOException {
		FileInputStream file = new FileInputStream(".\\src\\test\\resources\\Book3.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		Sheet sh = wb.getSheet(sheet);
		return sh.getRow(row).getCell(colom).toString();
	}

	public static String[][] multiple(String sheet) throws EncryptedDocumentException, IOException {
		FileInputStream file = new FileInputStream(".\\src\\test\\resources\\Book3.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		Sheet sh = wb.getSheet(sheet);
		int rows = sh.getPhysicalNumberOfRows();
		int colums = sh.getRow(0).getPhysicalNumberOfCells();
		String[][] str = new String[rows][colums];
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < colums; j++) {
				str[i][j] = sh.getRow(i).getCell(j).toString();
			}
		}
		return str;
	}
}
