import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginAndNavigationTest {

    public static void main(String[] args) {

        // Set path for ChromeDriver
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            // Open browser and navigate to URL
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/login");

            // Locate username and password fields
            WebElement username = driver.findElement(By.id("username"));
            WebElement password = driver.findElement(By.id("password"));

            // Enter credentials
            username.sendKeys("tomsmith");
            password.sendKeys("SuperSecretPassword!");

            // Click Login button
            driver.findElement(By.tagName("button")).click();

            Thread.sleep(2000);

            // Validate successful login
            String successMessage = driver.findElement(By.id("flash")).getText();

            if (successMessage.contains("You logged into a secure area!")) {
                System.out.println("LOGIN TEST PASSED");
            } else {
                System.out.println("LOGIN TEST FAILED");
            }

            // Navigation Test - Click Logout
            driver.findElement(By.cssSelector("a.button")).click();
            Thread.sleep(2000);

            // Validate navigation back to login page
            String pageText = driver.getPageSource();

            if (pageText.contains("Login Page")) {
                System.out.println("NAVIGATION TEST PASSED");
            } else {
                System.out.println("NAVIGATION TEST FAILED");
            }

        } catch (Exception e) {
            System.out.println("TEST EXECUTION FAILED");
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
        }
    }
}
