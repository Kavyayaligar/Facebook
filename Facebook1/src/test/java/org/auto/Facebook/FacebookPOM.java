package org.auto.Facebook;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class FacebookPOM {

    private final Page page;
    private final Locator loginButton;

    public FacebookPOM(Page page) {
        this.page = page;
        this.loginButton = page.locator("button[type='submit']"); // Updated selector
    }

    public void enterUsername(String username) {
        page.fill("#email", username);
    }

    public void enterPassword(String password) {
        page.fill("#pass", password);
    }

    public void clickLogin() {
        System.out.println("Waiting for login button...");
        loginButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.ATTACHED));
        loginButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        System.out.println("Login button is visible, clicking now...");
        loginButton.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return page.locator("//div[@class='_9ay7']").textContent().trim();
    }

    public void clickForgotPassword() {
        page.click("text=Forgotten password?");
    }

    public boolean isLoginPageLoaded() {
        return page.isVisible("#email") &&
               page.isVisible("#pass") &&
               page.isVisible("button[type='submit']");
    }
}
