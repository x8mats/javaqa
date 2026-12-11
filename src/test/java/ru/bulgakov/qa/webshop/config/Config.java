package ru.bulgakov.qa.webshop.config;

import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Config
{
    public static final String WEB_SHOP_URL = "https://demowebshop.tricentis.com";

    public static final String WEB_SHOP_REGISTRATION_URL = WEB_SHOP_URL + "/register";

    public static final String WEB_SHOP_LOGIN_URL = WEB_SHOP_URL + "/login";

    public static final WebDriverConfig config = ConfigFactory.create(WebDriverConfig.class, System.getProperties());

    public static WebDriverConfig getWebDriverConfig(){
    return config;
}

    public static ChromeOptions getSelenoidChromeOptions(){
        ChromeOptions options = new ChromeOptions();
        options.setCapability("browserVersion", config.browserVersion());
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Map<String, Object> selenoidOptions = new HashMap<>();
        selenoidOptions.put("name", "chin test");
        selenoidOptions.put("sessionTimeout", "15m");
        selenoidOptions.put("env", List.of("TZ=UTC"));
        selenoidOptions.put("labels", Map.of("manual", "true"));
        selenoidOptions.put("enableVideo", config.enableVideo());
        selenoidOptions.put("enableVNC", config.enableVNC());
        selenoidOptions.put("videoName", "CDS_" + ts + ".mp4");

        options.setCapability("selenoid:options", selenoidOptions);

        return options;
    }
}
