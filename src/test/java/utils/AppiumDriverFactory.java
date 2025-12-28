package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumDriverFactory {
    public static AndroidDriver createAndroidDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(Config.get("mobile.platformName"))
                .setPlatformVersion(Config.get("mobile.platformVersion"))
                .setDeviceName(Config.get("mobile.deviceName"))
                .setUdid(emptyToNull(Config.get("mobile.udid")))
                .setAppPackage(Config.get("mobile.appPackage"))
                .setAppActivity(Config.get("mobile.appActivity"))
                .setApp(emptyToNull(Config.get("mobile.app")))
                .setAutoGrantPermissions(Boolean.parseBoolean(Config.get("mobile.autoGrantPermissions")))
                .setNewCommandTimeout(DurationInSeconds(Config.get("mobile.newCommandTimeout")));

        try {
            return new AndroidDriver(new URL(Config.get("mobile.appiumServerUrl")), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL", e);
        }
    }

    private static Integer DurationInSeconds(String val) {
        try { return Integer.parseInt(val); } catch (Exception e) { return 120; }
    }

    private static String emptyToNull(String val) {
        return (val == null || val.trim().isEmpty()) ? null : val;
    }
}