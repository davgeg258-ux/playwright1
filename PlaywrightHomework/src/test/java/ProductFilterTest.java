package org.example;

import com.microsoft.playwright.*;
import org.example.pages.HomePage;
import org.junit.jupiter.api.*;

public class ProductFilterTest {
    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        // Step 2-ის მოთხოვნა: non-headless mode
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
    }

    @BeforeEach
    void setup() {
        context = browser.newContext();
        page = context.newPage();

        page.navigate("https://practicesoftwaretesting.com/");
    }

    @Test
    @DisplayName("Filter products by multiple categories and check summation")
    void testCategorySummation() {
        HomePage homePage = new HomePage(page);


        homePage.selectCategory("Hammer");
        page.waitForTimeout(1000);
        int hammerCount = homePage.getProductCount();
        System.out.println("First category (Hammer) count: " + hammerCount);


        homePage.selectCategory("Hand Saw");
        page.waitForTimeout(1000);
        int totalCount = homePage.getProductCount();
        System.out.println("Combined categories (Hammer + Hand Saw) count: " + totalCount);

        Assertions.assertTrue(totalCount > hammerCount,
                "The product list did not increase after selecting the second category!");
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