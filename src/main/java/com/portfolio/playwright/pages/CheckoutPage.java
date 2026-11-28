package com.portfolio.playwright.pages;
import com.microsoft.playwright.Page;
public class CheckoutPage extends BasePage {
    public CheckoutPage(Page page) { super(page); }
    public void enterCustomerDetails(String first, String last, String zip) { page.locator("[data-test='firstName']").fill(first); page.locator("[data-test='lastName']").fill(last); page.locator("[data-test='postalCode']").fill(zip); page.locator("[data-test='continue']").click(); }
    public void finishOrder() { page.locator("[data-test='finish']").click(); }
    public String confirmationText() { return page.locator("[data-test='complete-header']").innerText(); }
}
