package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By searchBox = By.id("twotabsearchtextbox");
    private final By cookieAcceptBtn = By.id("sp-cc-accept");
    private final By suggestionsPanel = By.id("nav-flyout-searchAjax");
    private final By suggestionsItems = By.cssSelector("#nav-flyout-searchAjax .s-suggestion");
    private final By suggestionsItemsAlt = By.cssSelector("[aria-label='Sugestões de pesquisa'] .s-suggestion");
    private final By hamburgerBtn = By.id("nav-hamburger-menu");
    private final By navMenu = By.id("nav-main");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://www.amazon.com.br");
        driver.manage().window().maximize();
        acceptCookiesIfPresent();
    }

    private void acceptCookiesIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(cookieAcceptBtn))
                    .click();
        } catch (TimeoutException ignored) {
            // sem banner de cookies
        }
    }

    public void typeInSearch(String text) {
        WebElement box = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        box.click();
        box.clear();
        box.sendKeys(text); // digite 5+ caracteres para sugestões
    }

    public List<WebElement> waitAndGetSuggestions() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionsPanel));
        } catch (TimeoutException ignored) {
        }

        wait.until(d -> d.findElements(suggestionsItems).size() > 0
                || d.findElements(suggestionsItemsAlt).size() > 0);

        List<WebElement> items = driver.findElements(suggestionsItems);
        if (items.isEmpty()) {
            items = driver.findElements(suggestionsItemsAlt);
        }
        return items;
    }

    public boolean isNavMenuVisible() {
        return !driver.findElements(navMenu).isEmpty();
    }

    public boolean isHamburgerVisible() {
        return !driver.findElements(hamburgerBtn).isEmpty();
    }
}