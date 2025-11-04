
package com.bank.wealth.utils;

import io.restassured.module.jsv.JsonSchemaValidator;
import java.io.InputStream;

public class SchemaValidator {

    public static void validateResponseSchema(io.restassured.response.Response response, String schemaPath) {
        InputStream schema = Thread.currentThread().getContextClassLoader().getResourceAsStream(schemaPath);
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(schema));
    }
}
