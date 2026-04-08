package pages

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until

/**
 * Page Object representing the Login screen.
 * Handles user authentication and initial app state.
 */
class LoginPage {
    private val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())

    /**
     * Authenticates a user with the provided credentials.
     * @param username The account username (e.g., standard_user)
     * @param password The account password (e.g., secret_sauce)
     */
    fun login(username: String, password: String) {
        // Wait for username field to be present before interacting
        device.wait(Until.findObject(By.desc("test-Username")), 5000)?.text = username

        // Input password and click the login button
        device.findObject(By.desc("test-Password"))?.text = password
        device.findObject(By.desc("test-LOGIN"))?.click()
    }

    /**
     * Checks if the user is on the login screen by looking for the Login button.
     */
    fun isAt(): Boolean {
        return device.hasObject(By.desc("test-LOGIN"))
    }
}