package pages

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until

/**
 * Page Object representing the Shopping Cart screen.
 */
class CartPage {
    private val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())

    /**
     * Clicks the Checkout button to proceed to the information screen.
     */
    fun proceedToCheckout() {
        val checkoutBtn = device.wait(Until.findObject(By.desc("test-CHECKOUT")), 5000)
        checkoutBtn?.click()
    }
}