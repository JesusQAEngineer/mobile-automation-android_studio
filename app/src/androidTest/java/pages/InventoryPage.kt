package pages

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.*

/**
 * Page Object for the Inventory screen.
 * Manages product interactions and navigation to the cart.
 */
class InventoryPage {
    private val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())

    fun addFirstProductToCart() {
        val addToCartBtn = device.wait(Until.findObject(By.desc("test-ADD TO CART")), 10000)
        addToCartBtn?.click()
    }

    fun goToCart() {
        device.findObject(By.desc("test-Cart"))?.click()
    }
}