package com.framework.common.utils;

import org.apache.poi.xssf.usermodel.*;
import java.io.*;

public class ExcelUtils {

    // ✅ READ
    public static String getCellData(String path, String sheet, int row, int col) {
        try {
            FileInputStream fis = new FileInputStream(path);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheetName = workbook.getSheet(sheet);

            String data = sheetName.getRow(row).getCell(col).toString();

            workbook.close();
            return data;

        } catch (Exception e) {
            return null;
        }
    }

    // ✅ WRITE
    public static void setCellData(String path, String sheet, int row, int col, String value) {
        try {
            File file = new File(path);
            XSSFWorkbook workbook;
            XSSFSheet sheetName;

            if (!file.exists() || file.length() == 0) {
                workbook = new XSSFWorkbook();
                sheetName = workbook.createSheet(sheet);
            } else {
                FileInputStream fis = new FileInputStream(file);
                workbook = new XSSFWorkbook(fis);
                sheetName = workbook.getSheet(sheet);
                if (sheetName == null) {
                    sheetName = workbook.createSheet(sheet);
                }
                fis.close();
            }

            if (sheetName.getRow(row) == null) {
                sheetName.createRow(row);
            }

            if (sheetName.getRow(row).getCell(col) == null) {
                sheetName.getRow(row).createCell(col);
            }

            sheetName.getRow(row).getCell(col).setCellValue(value);

            FileOutputStream fos = new FileOutputStream(path);
            workbook.write(fos);

            fos.close();
            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}