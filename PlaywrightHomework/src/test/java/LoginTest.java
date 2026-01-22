package org.example;

import com.microsoft.playwright.*;
import org.example.pages.LoginPage; // აუცილებლად დააიმპორტე
import org.junit.jupiter.api.*;

public class LoginTest {
    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;


    String email = "testuser@gmail.com";
    String password = "Complex!Pass@2026!";

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
    }

    @BeforeEach
    void setup() {
        context = browser.newContext();
        page = context.newPage();
    }

    @Test
    @DisplayName("success")
    void testLogin() {
        LoginPage loginPage = new LoginPage(page);


        loginPage.login(email, password);

        page.waitForURL("**/account");
        Assertions.assertTrue(page.url().contains("account"), "url not valid");

        System.out.println("login success!");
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