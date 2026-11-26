package com.clinicaltrail.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.IOException;
import java.io.InputStream;

public class ExcelUtil1 {
    private static final Logger log = LogManager.getLogger(ExcelUtil1.class);
    static final String TEST_DATA_FILE = "TestData.xlsx";

    // rowNum is the Excel row number: 1 is the header row, 2 is the first data row
    public static String getCellData(String sheetName, String columnName, int rowNum){
        DataFormatter formatter = new DataFormatter();
        try(InputStream fis = ExcelUtil1.class.getClassLoader().getResourceAsStream(TEST_DATA_FILE)){
            if(fis == null){
                throw new IllegalStateException(TEST_DATA_FILE + " not found on classpath");
            }
            try(Workbook workbook = new XSSFWorkbook(fis)){
                Sheet sheet = workbook.getSheet(sheetName);
                if(sheet == null){
                    throw new IllegalArgumentException("Sheet not found: " + sheetName);
                }

                Row header = sheet.getRow(0);

                if(header == null){
                    log.warn("Header row is empty in sheet {}", sheetName);
                }

                int unameColInd = -1;
                int pwdColInd = -1;

                for(Cell cell : header){
                    String headerVal = formatter.formatCellValue(cell).trim();

                    if(headerVal.equalsIgnoreCase("username")){
                        unameColInd = cell.getColumnIndex();
                    }else if(headerVal.equalsIgnoreCase("password")){
                        pwdColInd = cell.getColumnIndex();
                    }
                }

                if(unameColInd == -1 || pwdColInd == -1){
                    log.warn("Could not find username/password headers in sheet {}", sheetName);
                }

                Row row = sheet.getRow(rowNum - 1);

                if(row != null && columnName.equalsIgnoreCase("username")) {
                    return formatter.formatCellValue(row.getCell(unameColInd)).trim();
                }else if (row != null && columnName.equalsIgnoreCase("password")){
                    return formatter.formatCellValue(row.getCell(pwdColInd)).trim();
                }
                throw new IllegalArgumentException("No value found for " + columnName + " in row " + rowNum + " of " + sheetName);
            }
        }catch (IOException e){
            throw new RuntimeException("Could not read " + TEST_DATA_FILE, e);
        }
    }
}
