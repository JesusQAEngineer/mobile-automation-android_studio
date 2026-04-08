package pages

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.*
import org.junit.Assert.assertTrue

/**
 * Page Object representing the Checkout flow in Swag Labs Mobile app.
 */
class CheckoutPage {
    private val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())

    /**
     * Proceeds from the Cart screen to the Information entry screen.
     */
    fun proceedToCheckout() {
        val btnCheckout = device.wait(Until.findObject(By.desc("test-CHECKOUT")), 5000)
        btnCheckout?.click()
    }

    /**
     * Fills the user's shipping information and continues.
     */
    fun fillInformation(firstName: String, lastName: String, zip: String) {
        device.wait(Until.findObject(By.desc("test-First Name")), 5000)?.text = firstName
        device.findObject(By.desc("test-Last Name"))?.text = lastName
        device.findObject(By.desc("test-Zip/Postal Code"))?.text = zip
        device.findObject(By.desc("test-CONTINUE"))?.click()
    }

    /**
     * Scrolls down to find the Finish button and completes the order.
     */
    fun finishOrder() {
        val scrollable = UiScrollable(UiSelector().scrollable(true))
        try {
            // Native scroll search for the Finish button
            scrollable.scrollTextIntoView("FINISH")
        } catch (_: Exception) {
            // Fallback manual swipe if native scroll fails
            device.swipe(540, 1800, 540, 200, 20)
        }

        val btnFinish = device.wait(Until.findObject(By.desc("test-FINISH")), 5000)
        btnFinish?.click() ?: throw AssertionError("Finish button not found")
    }

    /**
     * Validates that the order was successfully placed.
     */
    fun verifySuccess() {
        val successText = device.wait(Until.findObject(By.textContains("THANK YOU")), 10000)
        assertTrue("Success message was not displayed", successText != null)
    }
}