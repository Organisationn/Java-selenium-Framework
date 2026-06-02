package com.automation.utils;

import org.apache.poi.xssf.usermodel.*;
import java.io.FileInputStream;

public class ExcelUtil {
    public static Object[][] getTestData(String filePath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

            Object[][] data = new Object[rowCount - 1][colCount];

            for (int i = 1; i < rowCount; i++) { // skip header
                XSSFRow row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {//index based . 10 col means 0 to  9
                    data[i - 1][j] = row.getCell(j).toString();
                }
            }

            workbook.close();
            return data;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}