package com.clinicaltrail.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelUtil2 {
    private static final Logger log = LogManager.getLogger(ExcelUtil2.class);

        public static Object[][] readExcelData(String filePath, String sheetName) throws IOException {
            try{
                FileInputStream fis = new FileInputStream(new File(filePath));
                Workbook workbook = new XSSFWorkbook(fis);
                Sheet sheet = workbook.getSheet(sheetName);

                DataFormatter formatter = new DataFormatter();

                int totalRows = sheet.getPhysicalNumberOfRows();
                int totalCols = sheet.getRow(0).getPhysicalNumberOfCells();

                log.debug("Excel sheet {}: rows={} cols={}", sheetName, totalRows, totalCols);

                Object[][] data = new Object[totalRows - 1][totalCols];

                for(int i=1; i<totalRows; i++){
                    var row = sheet.getRow(i);
                    for(int j=0; j<totalCols; j++){
                        var cell = row.getCell(j);
                        data[i-1][j] = formatter.formatCellValue(cell);
                    }
                }
                return data;
            }catch (IOException e){
                throw new RuntimeException("Could not read " + filePath, e);
            }
        }
}
