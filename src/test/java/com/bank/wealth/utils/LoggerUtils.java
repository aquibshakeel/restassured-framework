package com.bank.wealth.utils;

import org.apache.logging.log4j.*;
import io.qameta.allure.Allure;
import com.aventstack.extentreports.Status;
import com.bank.wealth.reports.TestListener;

import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggerUtils {

    private static final Logger logger = LogManager.getLogger(LoggerUtils.class);
    private static final String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    private static final String runLogPath = "logs/run_" + timestamp + ".log";

    /**
     * Logs an INFO message to Log4j, Allure, and Extent report
     */
    public static void info(String message) {
        logger.info(message);
        logToReport(Status.INFO, message);
    }

    /**
     * Logs a DEBUG message for detailed framework internals
     */
    public static void debug(String message) {
        logger.debug(message);
        // Extent doesn’t have DEBUG — use INFO level for report visualization
        logToReport(Status.INFO, "[DEBUG] " + message);
    }

    /**
     * Logs a WARN message
     */
    public static void warn(String message) {
        logger.warn(message);
        logToReport(Status.WARNING, message);
    }

    /**
     * Logs an ERROR message to Log4j and Extent
     */
    public static void error(String message) {
        logger.error(message);
        logToReport(Status.FAIL, message);
    }

    /**
     * Central method to push logs to both Allure and Extent
     */
    private static void logToReport(Status status, String message) {
        try {
            Allure.step(message);
            if (TestListener.getTest() != null) {
                TestListener.getTest().log(status, message);
            }
        } catch (Exception e) {
            logger.error("Failed to log to report: " + e.getMessage());
        }
    }


    public static String getRunLogPath() {
        return runLogPath;
    }
}
