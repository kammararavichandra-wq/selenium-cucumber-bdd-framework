package com.qa.utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Reads test data from an Excel sheet. Row 0 is the header row,
 * so getRowData(sheet, 1) returns the first data row as columnName -> value.
 */
public final class ExcelReader {

    private static final String TEST_DATA_FILE = "testdata/TestData.xlsx";

    private ExcelReader() {
    }

    public static Map<String, String> getRowData(String sheetName, int rowNumber) {
        try (InputStream input = ExcelReader.class.getClassLoader().getResourceAsStream(TEST_DATA_FILE)) {
            if (input == null) {
                throw new IllegalStateException(TEST_DATA_FILE + " not found on the classpath");
            }
            try (Workbook workbook = WorkbookFactory.create(input)) {
                Sheet sheet = workbook.getSheet(sheetName);
                if (sheet == null) {
                    throw new IllegalArgumentException("Sheet not found: " + sheetName);
                }
                Row header = sheet.getRow(0);
                Row row = sheet.getRow(rowNumber);
                if (row == null) {
                    throw new IllegalArgumentException("Row " + rowNumber + " not found in sheet " + sheetName);
                }

                DataFormatter formatter = new DataFormatter();
                Map<String, String> data = new LinkedHashMap<>();
                for (int col = 0; col < header.getLastCellNum(); col++) {
                    String key = formatter.formatCellValue(header.getCell(col));
                    String value = formatter.formatCellValue(row.getCell(col));
                    data.put(key, value);
                }
                return data;
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + TEST_DATA_FILE, e);
        }
    }
}
