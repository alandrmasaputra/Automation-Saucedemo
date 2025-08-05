package base;

import com.microsoft.playwright.*;
import constans.DefaultSetting;
import org.testng.annotations.*;
import pages.LoginPage;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    protected LoginPage loginPage;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setArgs(java.util.List.of("--start-maximized")));

        context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(null));

        page = context.newPage();

        page.navigate(DefaultSetting.WEB_URL);

        loginPage = new LoginPage(page);
    }

    @AfterClass
    public void teardown() {
        context.close();
        browser.close();
        playwright.close();
    }
}
