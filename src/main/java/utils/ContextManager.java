package utils;


import io.appium.java_client.AppiumDriver;

import io.appium.java_client.remote.SupportsContextSwitching;

import java.time.Duration;
import java.util.Set;

public class ContextManager {

    private final AppiumDriver driver;

    public ContextManager(AppiumDriver driver) {
        this.driver = driver;
    }

    /**
     * Switch to a specific context by name (e.g., WEBVIEW, NATIVE_APP).
     * Will wait until the context appears or timeout.
     */
    public void switchToContext(String contextName, int timeoutInSeconds) {
        long end = System.currentTimeMillis() + Duration.ofSeconds(timeoutInSeconds).toMillis();

        while (System.currentTimeMillis() < end) {
            Set<String> contexts = ((SupportsContextSwitching) driver).getContextHandles();
            for (String context : contexts) {
                if (context.contains(contextName)) {
                    ((SupportsContextSwitching) driver).context(context);
                    System.out.println("✅ Switched to context: " + context);
                    return;
                }
            }
            sleep(500); // wait half a second before retry
        }
        throw new RuntimeException("❌ Context not found within timeout: " + contextName);
    }

    /**
     * Switch to WebView automatically (first one found).
     * Waits until a WebView context becomes available.
     */
    public void switchToWebView(int timeoutInSeconds) {
        long end = System.currentTimeMillis() + Duration.ofSeconds(timeoutInSeconds).toMillis();

        while (System.currentTimeMillis() < end) {
            Set<String> contexts = ((SupportsContextSwitching) driver).getContextHandles();
            for (String context : contexts) {
                if (context.toLowerCase().contains("WEBVIEW_com.androidsample.generalstore")) {
                    ((SupportsContextSwitching) driver).context(context);
                    System.out.println("✅ Switched to WebView context: " + context);
                    return;
                }
            }
            sleep(500);
        }
        throw new RuntimeException("❌ No WebView context found within timeout!");
    }

    /**
     * Switch back to Native context.
     */
    public void switchToNative() {
        ((SupportsContextSwitching) driver).context("NATIVE_APP");
        System.out.println("✅ Switched back to Native context");
    }

    /**
     * Print all available contexts (debugging helper).
     */
    public void listAllContexts() {
    	sleep(20000);
        Set<String> contexts = ((SupportsContextSwitching) driver).getContextHandles();
        System.out.println("🔎 Available contexts:");
        for (String context : contexts) {
            System.out.println("  - " + context);
        }
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {}
    }
}

