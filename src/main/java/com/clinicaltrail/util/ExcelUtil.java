package com.clinicaltrail.util;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;

public class ExcelUtil {
    static final String TEST_DATA_FILE = "TestData.xlsx";

    // rowNum is the Excel row number: 1 is the header row, 2 is the first data row
    public static String getCellData(String sheetName, String columnName, int rowNum){
        DataFormatter formatter = new DataFormatter();
        try(InputStream is = ExcelUtil.class.getClassLoader().getResourceAsStream(TEST_DATA_FILE)){
            if(is == null){
                throw new IllegalStateException(TEST_DATA_FILE + " not found on classpath");
            }
            try(Workbook workbook = new XSSFWorkbook(is)){
                Sheet sheet = workbook.getSheet(sheetName);
                if(sheet == null){
                    throw new IllegalArgumentException("Sheet not found: " + sheetName);
                }

                Row header = sheet.getRow(0);
                int colNum = -1;
                for(int i = 0; i < header.getLastCellNum(); i++){
                    if(formatter.formatCellValue(header.getCell(i)).trim().equalsIgnoreCase(columnName)){
                        colNum = i;
                        break;
                    }
                }
                if(colNum < 0){
                    throw new IllegalArgumentException("Column not found in " + sheetName + ": " + columnName);
                }

                Row row = sheet.getRow(rowNum - 1);
                if(row == null){
                    throw new IllegalArgumentException("Row " + rowNum + " is empty in " + sheetName);
                }
                return formatter.formatCellValue(row.getCell(colNum)).trim();
            }
        }catch (IOException e){
            throw new RuntimeException("Could not read " + TEST_DATA_FILE, e);
        }
    }
}
