package tests

import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import pages.CartPage
import pages.CheckoutPage
import pages.InventoryPage
import pages.LoginPage
import utils.ReportUtils
import utils.ScreenshotWatcher

/**
 * End-to-End automated tests for the Swag Labs checkout workflow.
 * This suite ensures the app is correctly launched and the purchase funnel is functional.
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class CheckoutTest {
    @get:Rule
    val watcher = ScreenshotWatcher()
    private val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
    private val appPackage = "com.swaglabsmobileapp"

    private val loginPage = LoginPage()
    private val inventoryPage = InventoryPage()
    private val cartPage = CartPage()
    private val checkoutPage = CheckoutPage()

    /**
     * Setup method to ensure the application is launched before each test.
     */
    @Before
    fun setup() {
        // Start from the home screen
        device.pressHome()

        // Wait for the launcher to be ready
        val launcherPackage: String = device.launcherPackageName
        device.wait(Until.hasObject(By.pkg(launcherPackage).depth(0)), 5000)

        // Launch the Swag Labs application
        val context = ApplicationProvider.getApplicationContext<Context>()
        val intent = context.packageManager.getLaunchIntentForPackage(appPackage)
        intent?.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK) // Clear any previous state
        context.startActivity(intent)

        // Wait for the app to appear on screen
        device.wait(Until.hasObject(By.pkg(appPackage).depth(0)), 10000)
    }

    /**
     * Test Case: Complete a successful checkout process.
     * Validates the flow from login to order confirmation.
     */
    @Test
    fun testCompleteCheckoutFlow() {
        // Step 1: User Authentication
        loginPage.login("standard_user", "secret_sauce")
        ReportUtils.captureStep("Login_Success")

        // Step 2: Product Selection and Navigation
        inventoryPage.addFirstProductToCart()
        inventoryPage.goToCart()
        ReportUtils.captureStep("Cart_Review")

        // Step 3: Shopping Cart Confirmation
        cartPage.proceedToCheckout()

        // Step 4: Shipping Information Entry
        checkoutPage.fillInformation("Rick", "Richard", "12345")
        ReportUtils.captureStep("Order_Overview")

        // Step 5: Finalize Transaction
        // This method includes automatic scrolling logic
        checkoutPage.finishOrder()

        // Step 6: Order Success Assertion
        checkoutPage.verifySuccess()
        ReportUtils.captureStep("Checkout_Complete")
    }
}