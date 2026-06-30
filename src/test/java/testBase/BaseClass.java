

package testBase;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

    protected static WebDriver driver;

    @BeforeSuite
    public void setup() {

        // 1. Read config.properties

        // 2. Launch Browser

        // 3. Maximize Browser

        // 4. Delete Cookies

        // 5. Set Implicit Wait

        // 6. Open Application URL

        // 7. Login to Application

        // 8. Verify Dashboard

    }

    @AfterSuite
    public void tearDown() {

        // Logout

        // Close Browser

        if(driver != null) {
            driver.quit();
        }
    }

}