package com.tmb.reports;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.tmb.enums.ConfigProperties;
import com.tmb.enums.LogType;
import com.tmb.utils.PropertyUtils;
import com.tmb.utils.ScreenshotUtils;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

public final class FrameworkLogger {

    private FrameworkLogger() {}

    // Core logging consumers
    private static final Consumer<String> PASS = message -> ExtentManager.getExtentTest().pass(message);
    private static final Consumer<String> FAIL = message -> ExtentManager.getExtentTest().fail(message);
    private static final Consumer<String> SKIP = message -> ExtentManager.getExtentTest().skip(message);
    private static final Consumer<String> INFO = message -> ExtentManager.getExtentTest().info(message);
    private static final Consumer<String> WARN = message -> ExtentManager.getExtentTest().warning(message); // ✅ Added warn

    // Console output
    private static final Consumer<String> CONSOLE = message -> System.out.println("INFO ----> " + message);

    // Combined Extent + Console
    private static final Consumer<String> EXTENT_AND_CONSOLE = PASS.andThen(CONSOLE);

    // Screenshot attachment
    private static final Consumer<String> SCREENSHOT = message -> {
        ExtentManager.getExtentTest().info("Screenshot:",
                MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtils.getBase64Image()).build());
    };

    // Map for logs without screenshots
    private static final Map<LogType, Consumer<String>> MAP = new EnumMap<>(LogType.class);

    // Map for logs with screenshots
    private static final Map<LogType, Consumer<String>> SCREENSHOT_MAP = new EnumMap<>(LogType.class);

    static {
        // Without screenshots
        MAP.put(LogType.PASS, PASS);
        MAP.put(LogType.FAIL, FAIL.andThen(SCREENSHOT));
        MAP.put(LogType.SKIP, SKIP);
        MAP.put(LogType.INFO, INFO);
        MAP.put(LogType.WARN, WARN); // ✅ added
        MAP.put(LogType.CONSOLE, CONSOLE);
        MAP.put(LogType.EXTENTANDCONSOLE, EXTENT_AND_CONSOLE);

        // With screenshots
        SCREENSHOT_MAP.put(LogType.PASS, PASS.andThen(SCREENSHOT));
        SCREENSHOT_MAP.put(LogType.FAIL, FAIL.andThen(SCREENSHOT));
        SCREENSHOT_MAP.put(LogType.SKIP, SKIP.andThen(SCREENSHOT));
        SCREENSHOT_MAP.put(LogType.INFO, INFO);
        SCREENSHOT_MAP.put(LogType.WARN, WARN.andThen(SCREENSHOT)); // ✅ added
        SCREENSHOT_MAP.put(LogType.CONSOLE, CONSOLE);
        SCREENSHOT_MAP.put(LogType.EXTENTANDCONSOLE, EXTENT_AND_CONSOLE.andThen(SCREENSHOT));
    }

    // Main log method
    public static void log(LogType status, String message) {
        boolean takeScreenshot = PropertyUtils.get(ConfigProperties.PASSEDSTEPSSCREENSHOTS).equalsIgnoreCase("yes");
        if (takeScreenshot) {
            SCREENSHOT_MAP.getOrDefault(status, EXTENT_AND_CONSOLE).accept(message);
        } else {
            MAP.getOrDefault(status, EXTENT_AND_CONSOLE).accept(message);
        }
    }

    // Direct wrappers for convenience
    public static void pass(String message) {
        log(LogType.PASS, message);
    }

    public static void fail(String message) {
        log(LogType.FAIL, message);
    }

    public static void skip(String message) {
        log(LogType.SKIP, message);
    }

    public static void info(String message) {
        log(LogType.INFO, message);
    }

    public static void warn(String message) { // ✅ New method
        log(LogType.WARN, message);
    }

    public static void console(String message) {
        log(LogType.CONSOLE, message);
    }
}
