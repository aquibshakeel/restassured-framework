package com.bank.wealth.core;

import com.bank.wealth.config.ConfigReader;
import com.bank.wealth.utils.LoggerUtils;
import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {

    private static final ThreadLocal<String> lastRequest = new ThreadLocal<>();
    private static final ThreadLocal<String> lastResponse = new ThreadLocal<>();

    static {
        String baseUrl = ConfigReader.get("base.url");
        RestAssured.baseURI = baseUrl;
        LoggerUtils.info("Base URI set to: " + baseUrl);
    }

    /** 🔧 Common request builder that automatically includes API key header */
    public static RequestSpecification request() {
        String apiKey = ConfigReader.get("api.key"); // from config.properties

        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalArgumentException("API key is missing or empty. Please set 'api.key' in config.properties");
        }

        return RestAssured.given()
                .baseUri(RestAssured.baseURI)
                .header("x-api-key", apiKey) // ✅ add header correctly
                .contentType("application/json")
                .accept("application/json")
                .log().all();
    }

    public static Response post(String endpoint, Object body) {
        LoggerUtils.info("POST Request: " + endpoint);
        Response response = request().body(body).post(endpoint);
        storeRequestResponse("POST", endpoint, body, response);
        return response;
    }

    public static Response get(String endpoint) {
        LoggerUtils.info("GET Request: " + endpoint);
        Response response = request().get(endpoint);
        storeRequestResponse("GET", endpoint, null, response);
        return response;
    }

    public static Response put(String endpoint, Object body) {
        LoggerUtils.info("PUT Request: " + endpoint);
        Response response = request().body(body).put(endpoint);
        storeRequestResponse("PUT", endpoint, body, response);
        return response;
    }

    public static Response delete(String endpoint) {
        LoggerUtils.info("DELETE Request: " + endpoint);
        Response response = request().delete(endpoint);
        storeRequestResponse("DELETE", endpoint, null, response);
        return response;
    }

    private static void storeRequestResponse(String method, String endpoint, Object body, Response res) {
        try {
            String requestInfo = "Method: " + method + "\nEndpoint: " + endpoint + "\nBody: " + (body != null ? body : "N/A");
            String responseInfo = "Status Code: " + res.getStatusCode() + "\nBody:\n" + res.asPrettyString();

            lastRequest.set(requestInfo);
            lastResponse.set(responseInfo);

            LoggerUtils.info("✅ " + method + " " + endpoint + " Response: " + res.asPrettyString());
            Allure.addAttachment("Request - " + method, requestInfo);
            Allure.addAttachment("Response - " + method, responseInfo);
        } catch (Exception e) {
            LoggerUtils.error("Error capturing request/response: " + e.getMessage());
        }
    }

    public static String getLastRequest() {
        return lastRequest.get();
    }

    public static String getLastResponse() {
        return lastResponse.get();
    }
}
