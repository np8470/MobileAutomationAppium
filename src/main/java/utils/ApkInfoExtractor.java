package utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class ApkInfoExtractor {
	
	public static class ApkInfo {
			public final String appPackage;
			public final String appActivity;
			
			public ApkInfo(String appPackage, String appActivity) {
				this.appPackage = appPackage;
				this.appActivity = appActivity;
			}
			
			@Override public String toString() { return appPackage + " | " + appActivity; }
		}


		/**
		* Extracts package and launchable activity using `aapt dump badging`.
		* Requires Android build-tools `aapt` to be available in PATH.
		*/
		public static ApkInfo fromApk(String apkPath) {
		try {
			File apk = new File(apkPath);
			if (!apk.exists()) throw new IllegalArgumentException("APK not found: " + apk.getAbsolutePath());


		Process process = new ProcessBuilder("aapt", "dump", "badging", apk.getAbsolutePath())
						.redirectErrorStream(true)
						.start();
		
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
			String line;
			String pkg = null;
			String activity = null;
			while ((line = reader.readLine()) != null) {
				if (line.startsWith("package:")) {
				// e.g., package: name='io.appium.android.apis'
				int i = line.indexOf("name='");
					if (i >= 0) {
					String sub = line.substring(i + 6);
					pkg = sub.substring(0, sub.indexOf("'"));
					}
				}
				if (line.startsWith("launchable-activity:")) {
				// e.g., launchable-activity: name='io.appium.android.apis.ApiDemos'
				int i = line.indexOf("name='");
					if (i >= 0) {
					String sub = line.substring(i + 6);
					activity = sub.substring(0, sub.indexOf("'"));
					}
				}
			}
			process.waitFor();
			if (pkg == null || activity == null) {
				throw new RuntimeException("Could not parse package/activity from aapt output");
			}
				return new ApkInfo(pkg, activity);
			}
		} catch (Exception e) {
			throw new RuntimeException("Failed to extract appPackage/appActivity from APK: " + e.getMessage(), e);
		}
	}
}
