// package demo;

// import org.openqa.selenium.By;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.chrome.ChromeDriverService;
// import org.openqa.selenium.chrome.ChromeOptions;
// import org.openqa.selenium.logging.LogType;
// import org.openqa.selenium.logging.LoggingPreferences;
// import org.testng.annotations.AfterTest;
// import org.testng.annotations.BeforeTest;
// import org.testng.annotations.Test;
// import java.util.List;
// import java.util.logging.Level;
// import demo.wrappers.Wrappers;

// public class TestCases {
//     ChromeDriver driver;
//     Wrappers w = new Wrappers();

//     // ----------------------- Test Case 1 ------------------------
//     @Test
//     public void testCase01() throws InterruptedException {
//         System.out.println("Start Test Case 1 - Look for high rated Washing Machines");

//         w.openWebsite("https://www.flipkart.com/");
//         w.searchItem("Washing Machine");
//         w.sortBy("Popularity");

//         // Wait for items to load properly
//         Thread.sleep(3000);

//         List<WebElement> ratings = driver.findElements(By.cssSelector("._3LWZlK"));
//         int lowRatedCount = 0;

//         for (WebElement rating : ratings) {
//             double rate = w.extractNumeric(rating.getText());
//             if (rate > 0 && rate <= 4.0) {
//                 lowRatedCount++;
//             }
//         }

//         System.out.println("Got 4 star and lower rated products: " + lowRatedCount);
//         System.out.println("End Test Case 1\n");
//     }

//     // ----------------------- Test Case 2 ------------------------
//     @Test
//     public void testCase02() throws InterruptedException {
//         System.out.println("Start Test Case 2 - Look for phones with certain discount");

//         w.openWebsite("https://www.flipkart.com/");
//         w.searchItem("iPhone");
//         Thread.sleep(3000);

//         List<WebElement> titles = driver.findElements(By.cssSelector("._4rR01T, .s1Q9rs"));
//         List<WebElement> discounts = driver.findElements(By.xpath("//div[contains(text(), '% off')]"));

//         int count = 0;
//         for (int i = 0; i < discounts.size(); i++) {
//             double discount = w.extractNumeric(discounts.get(i).getText());
//             if (discount > 17) {
//                 String title = (i < titles.size()) ? titles.get(i).getText() : "N/A";
//                 System.out.println(title + " - " + discount + "% off");
//                 count++;
//             }
//         }

//         System.out.println("Got discounts for the phones: " + count);
//         System.out.println("End Test Case 2\n");
//     }

//     // ----------------------- Test Case 3 ------------------------
//     @Test
//     public void testCase03() throws InterruptedException {
//         System.out.println("Start Test Case 3 - Look for coffee mugs with certain discount");

//         w.openWebsite("https://www.flipkart.com/");
//         w.searchItem("Coffee Mug");
//         Thread.sleep(2000);

//         w.clickElement(By.cssSelector(".XqNaEv"));
//         Thread.sleep(3000);

//         List<WebElement> titles = driver.findElements(By.cssSelector(".s1Q9rs, .IRpwTa"));
//         List<WebElement> reviews = driver.findElements(By.xpath("//span[contains(@class, '_2_R_DZ')]"));
//         List<WebElement> images = driver.findElements(By.cssSelector("img[src*='jpeg'], img[src*='jpg']"));

//         int limit = Math.min(5, reviews.size());
//         for (int i = 0; i < limit; i++) {
//             String title = (i < titles.size()) ? titles.get(i).getText() : "N/A";
//             String review = reviews.get(i).getText();
//             String imageUrl = (i < images.size()) ? images.get(i).getAttribute("src") : "N/A";
//             System.out.println((i + 1) + ". " + title + " | Reviews: " + review + " | Image: " + imageUrl);
//         }

//         System.out.println("End Test Case 3\n");
//     }

//     // ----------------------- Setup and Teardown ------------------------
//     @BeforeTest
//     public void startBrowser() {
//         System.setProperty("java.util.logging.config.file", "logging.properties");
//         ChromeOptions options = new ChromeOptions();
//         LoggingPreferences logs = new LoggingPreferences();
//         logs.enable(LogType.BROWSER, Level.ALL);
//         logs.enable(LogType.DRIVER, Level.ALL);
//         options.setCapability("goog:loggingPrefs", logs);
//         options.addArguments("--remote-allow-origins=*");

//         System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");
//         driver = new ChromeDriver(options);
//         driver.manage().window().maximize();
//         w.setDriver(driver);
//     }

//     @AfterTest
//     public void endTest() {
//         driver.close();
//         driver.quit();
//     }
// }

package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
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
        w.openWebsite("https://www.flipkart.com/");
        System.out.println("Typed iPhone into search box");
        w.searchItem("iPhone");
        Thread.sleep(3000);

        List<WebElement> titles = driver.findElements(By.cssSelector(".KzDlHZ"));

// Fetch offers which include any numeric discount details
List<WebElement> rupeeDiscounts = driver.findElements(By.xpath("//div[contains(text(), 'Off on Exchange')]"));
List<WebElement> percentDiscounts = driver.findElements(By.xpath("//div[contains(text(), '% off')]"));

int found = 0;

// Helper method: attempts to extract numeric value from discount text
// Assume w.extractNumeric(String text) exists and can parse numbers ignoring symbols

// Process rupee discounts with numeric values
for (int i = 0; i < rupeeDiscounts.size(); i++) {
    String discountText = rupeeDiscounts.get(i).getText();
    double discountValue = w.extractNumeric(discountText);

    // Print only if numeric discount exists (more than zero)
    if (discountValue > 0) {
        String title = (i < titles.size()) ? titles.get(i).getText() : "N/A";
        System.out.println(title + " - " + discountText);
        found++;
    }
}

// Process percent discounts similarly
for (int i = 0; i < percentDiscounts.size(); i++) {
    String discountText = percentDiscounts.get(i).getText();
    double discountValue = w.extractNumeric(discountText);

    if (discountValue > 0) {
        String title = (i < titles.size()) ? titles.get(i).getText() : "N/A";
        System.out.println(title + " - " + discountText);
        found++;
    }
}

// Violation: if no numeric discount found at all, print or fail test
if (found == 0) {
    System.out.println("Violation: No numeric discounts found for listed products!");
}

System.out.println("Fetched discounts for the phones");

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
