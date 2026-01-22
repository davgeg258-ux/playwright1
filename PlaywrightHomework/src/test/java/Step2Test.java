package org.example;

import com.microsoft.playwright.*;
import org.example.pages.RegisterPage;
import org.junit.jupiter.api.*;

public class Step2Test {
    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;


    String email = "testuser@gmail.com";
    String password = "Complex!Pass@2026!";

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        // non-headless mode (headless: false)
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(500));
    }

    @BeforeEach
    void setup() {
        context = browser.newContext();
        page = context.newPage();


        RegisterPage registerPage = new RegisterPage(page);
        registerPage.register("Nika", "Tester", email, password);
    }

    @Test
    void testRegistrationAndLoginURL() {

        Assertions.assertTrue(page.url().contains("login"));
        System.out.println("Registration successfully completed.\n");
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