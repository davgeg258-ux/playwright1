package org.example.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

public class RegisterPage {
    private final Page page;

    public RegisterPage(Page page) {
        this.page = page;
    }

    public void register(String firstName, String lastName, String email, String password) {
        page.navigate("https://practicesoftwaretesting.com/auth/register");


        page.waitForSelector("#first_name");

        page.locator("#first_name").fill(firstName);
        page.locator("#last_name").fill(lastName);

        page.locator("#dob").fill("1990-01-01");
        page.locator("#street").fill("Rustaveli Ave 1");
        page.locator("#postal_code").fill("0101");
        page.locator("#city").fill("Tbilisi");
        page.locator("#state").fill("Georgia");


        page.selectOption("#country", new SelectOption().setValue("GE"));

        page.locator("#phone").fill("555123456");

        page.locator("#email").fill(email);
        page.locator("#password").fill(password);

        page.locator("button[type='submit']").click();

        page.waitForURL("**/auth/login", new Page.WaitForURLOptions().setTimeout(10000));
    }
}