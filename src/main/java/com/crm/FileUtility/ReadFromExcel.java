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
}
