package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    protected static WebDriver driver;

    // Used to share WebDriver instance from TestCases
    public void setDriver(WebDriver d) {
        driver = d;
    }

    // Wrapper to open a website
    public void openWebsite(String url) {
        driver.get(url);
    }

    // Wrapper to search for a product
    public void searchItem(String query) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        searchBox.clear();
        searchBox.sendKeys(query);
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(2000); // Wait for results to load
    }

    // Wrapper to click on sort option
    public void sortBy(String optionText) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    // Wait for "Sort By" text to appear
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Sort By']")));

    // Now click on the sorting option like "Popularity"
    WebElement sortOption = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//div[contains(@class,'zg-M3Z') and text()='" + optionText + "']")));
    sortOption.click();
}


    // Wrapper to click element using locator
    public void clickElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ratingFilter = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@title='4★ & above']")));
        ratingFilter.click();

    }

    // Wrapper to get all text elements using locator
    public List<String> getTexts(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return elements.stream()
                .map(WebElement::getText)
                .filter(text -> !text.trim().isEmpty())
                .collect(Collectors.toList());
    }

    // Wrapper to get attribute values (e.g., src)
    public List<String> getAttributes(By locator, String attribute) {
        List<WebElement> elements = driver.findElements(locator);
        return elements.stream()
                .map(e -> e.getAttribute(attribute))
                .filter(attr -> attr != null && !attr.trim().isEmpty())
                .collect(Collectors.toList());
    }

    // Wrapper to safely convert text like "4.5" or "₹23,999" or "23% off" into numeric value
    public double extractNumeric(String text) {
        try {
            String num = text.replaceAll("[^0-9.]", "");
            if (num.isEmpty()) return 0;
            return Double.parseDouble(num);
        } catch (Exception e) {
            return 0;
        }
    }

    // Wrapper to wait for element visibility
    public void waitForElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
