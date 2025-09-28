package org.selcuk.browserFactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeDriverManager implements BrowserManager {
    WebDriver driver;
    @Override
    public WebDriver initializeDriver() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("start-maximized");
        chromeOptions.addArguments("-headed");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(chromeOptions);
        return driver;
    }
}
