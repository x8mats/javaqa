package ru.bulgakov.qa;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.bulgakov.qa.webshop.config.WebDriverConfig;
import ru.bulgakov.qa.webshop.util.AttachManager;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Selenide.clearBrowserCookies;
import static com.codeborne.selenide.Selenide.clearBrowserLocalStorage;
import static ru.bulgakov.qa.webshop.config.Config.getSelenoidChromeOptions;
import static ru.bulgakov.qa.webshop.config.Config.getWebDriverConfig;

public class TestBase {

    private static final WebDriverConfig config = getWebDriverConfig();

    @BeforeAll
    static void setUp() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());

        Configuration.browserSize=config.browserSize();
        Configuration.browser=config.browser();

        if ("remote".equals(System.getProperty("run"))) {
            Configuration.remote =
                    "https://" + config.selenoidUser() + ":" + config.selenoidPassword() + "@" + config.selenoidUrl();
            Configuration.browserCapabilities = getSelenoidChromeOptions();
        }
    }

    @BeforeEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    @AfterEach
    void after(){
        clearBrowserCookies();
        clearBrowserLocalStorage();

        AttachManager.takeScreenshot();
        AttachManager.pageSource();
        AttachManager.browserConsoleLogs();

        if ("remote".equals(config.run())){
            AttachManager.addVideo();
        }
    }

//    @BeforeEach
//    void tearDown() {
//        Selenide.closeWebDriver();
//    }
}