package com.bank.wealth.utils;

public interface DataReader {
    /**
     * Reads a file and returns Object[][] suitable for TestNG @DataProvider
     * @param path resource path
     * @return Object[][] data
     */
    Object[][] read(String path);
}
