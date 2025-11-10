package demo;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.List;
import java.util.logging.Level;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers w = new Wrappers();

    // Test Case 1
    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Start Test case: testCase01");
        System.out.println("Test Case 1 - Look for high rated Washing Machines");
        System.out.println("Navigated to the flipkart");
        w.openWebsite("https://www.flipkart.com/");
        System.out.println("Typed Washing Machine into search box");
        w.searchItem("Washing Machine");
        w.sortBy("Popularity");
        Thread.sleep(3000);

        List<WebElement> ratings = driver.findElements(By.cssSelector(".Y1HWO0"));
        int count = 0;
        for (WebElement rating : ratings) {
            double rate = w.extractNumeric(rating.getText());
            if (rate > 0 && rate <= 4.0) {
                count++;
            }
        }
        System.out.println("Got 4 star and lower rated products");
        System.out.println("End Test case: testCase01");
    }

    // Test Case 2
    @Test
    public void testCase02() throws InterruptedException {
        System.out.println("Start Test case: testCase02");
        System.out.println("Test Case 2 - Look for phones with certain discount");

        // Open Flipkart and search for iPhone
        w.openWebsite("https://www.flipkart.com/");
        System.out.println("Typed iPhone into search box");
        w.searchItem("iPhone");
        Thread.sleep(4000);

        // Wait for products to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("div.yKfJKb.row")));

        // Get all product containers
        List<WebElement> products = driver.findElements(By.cssSelector("div.yKfJKb.row"));
        int found = 0;

        for (WebElement product : products) {
            try {
                // Get product title
                String title = product.findElement(By.cssSelector(".KzDlHZ")).getText();

                // Get all offer/discount parts
                List<WebElement> offerParts = product.findElements(By.cssSelector("div.yiggsN.O5Fpg8"));

                if (!offerParts.isEmpty()) {
                    // Join text from sibling elements like "Upto ₹41,400 Off on Exchange"
                    StringBuilder offerText = new StringBuilder();
                    for (WebElement part : offerParts) {
                        offerText.append(part.getText().trim()).append(" ");
                    }

                    String discountFull = offerText.toString().trim();

                    if (!discountFull.isEmpty()) {
                        System.out.println(title + " - " + discountFull);
                        found++;
                    }
                }
            } catch (Exception ignored) {
                // Safely skip any missing product data
            }
        }

        // Validation message
        if (found == 0) {
            System.out.println("Violation: No numeric discounts found for listed products!");
        } else {
            System.out.println("Got discounts for the phones");
        }

        System.out.println("End Test case: testCase02");
    }

    // Test Case 3
    @Test
    public void testCase03() throws InterruptedException {
        System.out.println("Start Test case: testCase03");
        System.out.println("Test Case 3 - Look for coffee mugs with certain discount");
        w.openWebsite("https://www.flipkart.com/");
        System.out.println("Typed Coffee Mug into search box");
        w.searchItem("Coffee Mug");
        Thread.sleep(2000);
        w.clickElement(By.cssSelector(".XqNaEv"));
        Thread.sleep(3000);

        List<WebElement> titles = driver.findElements(By.cssSelector(".s1Q9rs, .IRpwTa"));
        List<WebElement> reviews = driver.findElements(By.xpath("//span[contains(@class, '_2_R_DZ')]"));
        List<WebElement> images = driver.findElements(By.cssSelector("img[src*='jpeg'], img[src*='jpg']"));

        int limit = Math.min(5, reviews.size());
        for (int i = 0; i < limit; i++) {
            String title = (i < titles.size()) ? titles.get(i).getText() : "N/A";
            String imageUrl = (i < images.size()) ? images.get(i).getAttribute("src") : "N/A";
            System.out.println((i + 1) + ". " + title + " | Image: " + imageUrl);
        }
        System.out.println("Got review cound for the coffee mugs");
        System.out.println("End Test case: testCase03");
    }

    @BeforeTest
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        w.setDriver(driver);
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();
    }
}
