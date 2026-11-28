package com.portfolio.playwright.pages;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
public class ProductsPage extends BasePage {
    private final Locator inventoryTitle, cartLink;
    public ProductsPage(Page page) { super(page);
        inventoryTitle=page.locator("[data-test='title']");
        cartLink=page.locator("[data-test='shopping-cart-link']"); }
    public boolean isLoaded() {
        return inventoryTitle.isVisible() && inventoryTitle.innerText().equals("Products"); }
    public void addProduct(String productName) {
        page.locator(".inventory_item").filter(new Locator.FilterOptions().setHasText(productName)).locator("button").click(); }
    public void openCart() {
        cartLink.click();
    }
    public int cartBadgeCount() {
        Locator badge=page.locator("[data-test='shopping-cart-badge']");
        return badge.count()==0 ? 0 : Integer.parseInt(badge.innerText());
    }
}
