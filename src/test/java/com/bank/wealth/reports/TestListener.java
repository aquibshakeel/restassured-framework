package com.bank.wealth.reports;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.qameta.allure.Allure;
import org.testng.*;
import com.bank.wealth.utils.LoggerUtils;
import com.bank.wealth.core.ApiClient;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    static {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportPath = "build/reports/extent/Run_" + timestamp + ".html";
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setReportName("ReqRes API Automation Report");
        spark.config().setDocumentTitle("ReqRes API Test Results");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest t = extent.createTest(result.getMethod().getDescription());
        test.set(t);
        LoggerUtils.info("=== STARTING TEST: " + result.getMethod().getDescription() + " ===");
        Allure.step("Starting Test: " + result.getMethod().getDescription());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "✅ " + result.getMethod().getDescription());
        LoggerUtils.info("Test Passed: " + result.getMethod().getDescription());
        Allure.step("✅ Test Passed: " + result.getMethod().getDescription());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "❌ " + result.getThrowable());
        LoggerUtils.error("Test Failed: " + result.getThrowable().getMessage());

        // Attach request/response (if available)
        String req = ApiClient.getLastRequest();
        String res = ApiClient.getLastResponse();

        if (req != null) {
            test.get().log(Status.INFO, "<b>Request:</b><pre>" + req + "</pre>");
            Allure.addAttachment("Request", "application/json", req);
        }
        if (res != null) {
            test.get().log(Status.INFO, "<b>Response:</b><pre>" + res + "</pre>");
            Allure.addAttachment("Response", "application/json", res);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "⚠️ Skipped: " + result.getMethod().getDescription());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        try {
            File logFile = new File(LoggerUtils.getRunLogPath());
            if (logFile.exists()) {
                Allure.addAttachment("Execution Log", new FileInputStream(logFile));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
