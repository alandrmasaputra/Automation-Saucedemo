package pages;

import com.microsoft.playwright.*;

public class LoginPage {
    protected final Page page;

    // Locators
    protected String usernameField = "xpath=//input[@name = 'username']";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void inputUsername(String username){
        page.fill(usernameField, username);
    }
}
