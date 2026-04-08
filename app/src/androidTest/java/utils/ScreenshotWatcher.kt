package utils

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import java.io.File

/**
 * Utility to automatically capture screenshots when an automated test fails.
 * Uses a public directory to ensure accessibility via ADB.
 */
class ScreenshotWatcher : TestWatcher() {
    private val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())

    override fun failed(e: Throwable?, description: Description?) {
        // Get the name of the test method that failed
        val methodName = description?.methodName ?: "unknown_test"
        val timestamp = System.currentTimeMillis()

        // Define a public path on the device's storage for easier extraction
        val errorDir = File("/sdcard/Download/SwagLabsReports/errors")

        // Ensure the directory exists
        if (!errorDir.exists()) {
            errorDir.mkdirs()
        }

        // Create the file with a descriptive name
        val screenshotFile = File(errorDir, "ERROR_${methodName}_${timestamp}.png")

        // Take the screenshot using UI Automator
        val success = device.takeScreenshot(screenshotFile)

        if (success) {
            println("Test Failed: Screenshot saved to ${screenshotFile.absolutePath}")
        } else {
            println("Test Failed: Could not capture screenshot at ${screenshotFile.absolutePath}")
        }
    }
}