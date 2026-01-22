package org.example.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String email, String password) {

        page.navigate("https://practicesoftwaretesting.com/auth/login");

        page.locator("#email").fill(email);
        page.locator("#password").fill(password);

        page.locator(".btnSubmit").click();
    }
}
