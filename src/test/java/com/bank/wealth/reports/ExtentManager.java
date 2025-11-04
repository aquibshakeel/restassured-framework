
package com.bank.wealth.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent;

    public synchronized static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter("build/extent-report.html");
            reporter.config().setReportName("ReqRes API Automation - Wealth Demo");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}
