
package com.bank.wealth.stubs;

public class DBStub {
    public static void insert(String table, String data) {
        System.out.println("[DBStub] Pretend inserting into table " + table + ": " + data);
    }

    public static String query(String sql) {
        System.out.println("[DBStub] Pretend querying DB: " + sql);
        return "{\"result\":\"mocked\"}";
    }
}
