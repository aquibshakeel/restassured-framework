package com.bank.wealth.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtils implements DataReader {

    public static Object[][] toDataProvider(String resourcePath, String sheetName, boolean skipHeader) {
        List<String[]> rows = readSheet(resourcePath, sheetName, skipHeader);
        Object[][] data = new Object[rows.size()][];
        for (int i = 0; i < rows.size(); i++) data[i] = rows.get(i);
        return data;
    }

    private static List<String[]> readSheet(String resourcePath, String sheetName, boolean skipHeader) {
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath);
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = (sheetName == null) ? workbook.getSheetAt(0) : workbook.getSheet(sheetName);
            List<String[]> rows = new ArrayList<>();

            Iterator<Row> rowIterator = sheet.iterator();
            if (skipHeader && rowIterator.hasNext()) rowIterator.next();

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                int lastCell = row.getLastCellNum();
                String[] cells = new String[lastCell <= 0 ? 0 : lastCell];

                for (int i = 0; i < cells.length; i++) {
                    Cell cell = row.getCell(i, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                    cells[i] = readCellAsString(cell);
                }
                rows.add(cells);
            }
            return rows;
        } catch (Exception e) {
            throw new RuntimeException("Failed to read Excel: " + resourcePath, e);
        }
    }

    private static String readCellAsString(Cell cell) {
        if (cell == null) return "";

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) {
                    yield String.valueOf(cell.getDateCellValue().getTime());
                } else {
                    double d = cell.getNumericCellValue();
                    if (d == Math.floor(d)) yield String.valueOf((long) d);
                    else yield String.valueOf(d);
                }
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> {
                try {
                    yield cell.getStringCellValue();
                } catch (Exception ex) {
                    yield String.valueOf(cell.getNumericCellValue());
                }
            }
            case BLANK, ERROR -> "";
            default -> "";
        };
    }

    @Override
    public Object[][] read(String path) {
        return toDataProvider(path, null, true);
    }
}
