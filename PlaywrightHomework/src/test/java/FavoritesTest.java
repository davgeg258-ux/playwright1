package org.example;

import com.microsoft.playwright.*;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.junit.jupiter.api.*;

public class FavoritesTest {
    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;

    // Credentials - Replace with your actual registered data
    String email = "testuser@gmail.com";
    String password = "Complex!Pass@2026!";
    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(800)); // SlowMo helps visualize the actions
    }

    @BeforeEach
    void setup() {
        // Create a fresh browser context for each test to ensure clean state
        context = browser.newContext();
        page = context.newPage();
    }

    @Test
    @DisplayName("Test: Add Random Product to Favorites and Verify After Re-login")
    void testFavoritesFlow() {
        LoginPage loginPage = new LoginPage(page);
        HomePage homePage = new HomePage(page);

        // Step 1: Login to the application
        System.out.println("Step 1: Logging in...");
        loginPage.login(email, password);
        page.waitForURL("**/account");

        // Step 2: Navigate to Home and pick a random product
        System.out.println("Step 2: Selecting a random product...");
        page.navigate("https://practicesoftwaretesting.com/");
        homePage.openRandomProduct();

        // Step 3: Add the product to favorites
        System.out.println("Step 3: Clicking 'Add to Favorites'...");
        Locator favBtn = page.locator("#btn-add-to-favorites");
        favBtn.scrollIntoViewIfNeeded();
        // Force click is used in case of overlapping UI elements
        favBtn.click(new Locator.ClickOptions().setForce(true));

        page.waitForSelector(".toast-body");
        System.out.println("Product successfully added to favorites!");

        page.waitForTimeout(3000);

        // Step 4: Logout from the system
        System.out.println("Step 4: Logging out...");
        page.locator("[data-testid=\"nav-menu\"]").click();


        page.locator("[data-testid=\"nav-sign-out\"]").dispatchEvent("click");

        page.waitForURL("**/login");


        System.out.println("Step 5: Re-logging to verify persistence...");
        loginPage.login(email, password);
        page.waitForURL("**/account");

        // Step 6: Navigate to the Favorites page
        System.out.println("Step 6: Checking the favorites list...");
        page.navigate("https://practicesoftwaretesting.com/account/favorites");

        // Wait for product cards to load in the list
        page.waitForSelector(".card");
        int finalCount = page.locator(".card").count();

        System.out.println("Found " + finalCount + " item(s) in favorites.");
        Assertions.assertTrue(finalCount > 0, "Error: Favorites list is empty after re-login!");
    }

    @AfterEach
    void tearDown() {
        context.close();
    }

    @AfterAll
    static void closeBrowser() {
        playwright.close();
    }
}