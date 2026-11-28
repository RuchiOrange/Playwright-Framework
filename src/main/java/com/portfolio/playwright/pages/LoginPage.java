package com.portfolio.playwright.pages;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
public class LoginPage extends BasePage {
    private final Locator username, password, loginButton, errorMessage;
    public LoginPage(Page page) { super(page); username=page.locator("[data-test='username']"); password=page.locator("[data-test='password']"); loginButton=page.locator("[data-test='login-button']"); errorMessage=page.locator("[data-test='error']"); }
    public void login(String user, String pass) { username.fill(user); password.fill(pass); loginButton.click(); }
    public String errorText() { return errorMessage.innerText(); }
}
