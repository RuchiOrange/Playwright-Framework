package com.portfolio.playwright.pages;
import com.microsoft.playwright.Page;
public class CartPage extends BasePage {
    public CartPage(Page page) { super(page); }
    public boolean containsProduct(String productName) { return page.locator(".cart_item").filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(productName)).count()>0; }
    public void checkout() { page.locator("[data-test='checkout']").click(); }
}
