package com.bank.wealth.utils;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvUtils implements DataReader {

    /**
     * Read CSV from resources and return Object[][] for TestNG
     */
    public static Object[][] toDataProvider(String resourcePath, boolean skipHeader) {
        List<String[]> rows = new ArrayList<>();
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            String line;
            if (skipHeader) br.readLine(); // skip header row

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",", -1); // keep empty cells
                rows.add(values);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read CSV: " + resourcePath, e);
        }

        Object[][] data = new Object[rows.size()][];
        for (int i = 0; i < rows.size(); i++) data[i] = rows.get(i);
        return data;
    }

    @Override
    public Object[][] read(String path) {
        return toDataProvider(path, true);
    }
}
