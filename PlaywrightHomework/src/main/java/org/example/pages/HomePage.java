package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.Random;

public class HomePage {
    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }


    public void selectCategory(String categoryName) {

        page.locator("label:has-text('" + categoryName + "')").click();
        // ველოდებით გვერდის განახლებას
        page.waitForLoadState();
    }

    // ნაპოვნი პროდუქტების რაოდენობის დათვლა
    public int getProductCount() {
        // .card არის პროდუქტის ბლოკის კლასი ამ საიტზე
        return page.locator(".card").count();
    }
    public void openFirstProduct() {
        page.locator(".card").first().click();
    }
    public void openRandomProduct() {
        page.waitForSelector(".card");

        Locator allProducts = page.locator(".card");
        int count = allProducts.count();


        Random random = new Random();
        int randomIndex = random.nextInt(count);


        String productName = allProducts.nth(randomIndex).locator(".card-title").innerText();
        System.out.println("product: " + productName);

        // ვაკლიკებთ არჩეულს
        allProducts.nth(randomIndex).click();
    }
}