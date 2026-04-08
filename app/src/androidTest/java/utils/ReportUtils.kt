package utils

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import java.io.File

/**
 * Utility for capturing screenshots during successful test steps.
 * These screenshots are stored in a public directory for easy report generation.
 */
object ReportUtils {
    private val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())

    // Public path on the device's storage
    private const val SUCCESS_DIR = "/sdcard/Screenshots/SwagLabsReports/success"

    /**
     * Captures a screenshot of the current screen.
     * @param stepName A descriptive name for the milestone (e.g., "ProductAdded")
     */
    fun captureStep(stepName: String) {
        val reportDir = File("/sdcard/Download/SwagLabsReports/success")

        // Create directory if it doesn't exist
        if (!reportDir.exists()) {
            reportDir.mkdirs()
        }

        val timestamp = System.currentTimeMillis()
        val screenshotFile = File(reportDir, "STEP_${stepName}_${timestamp}.png")

        // Take the screenshot using UI Automator
        val isCaptured = device.takeScreenshot(screenshotFile)

        if (isCaptured) {
            println("Report Screenshot: $stepName saved to ${screenshotFile.absolutePath}")
        } else {
            println("Report Error: Could not capture step $stepName")
        }
    }
}