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

// import java.util.ArrayList;
// import java.util.List;
// import java.util.logging.Level;


// // import io.github.bonigarcia.wdm.WebDriverManager;
// import demo.wrappers.Wrappers;

// public class TestCases {
//     ChromeDriver driver;
//     Wrappers w = new Wrappers();


//     /*
//      * TODO: Write your tests here with testng @Test annotation. 
//      * Follow `testCase01` `testCase02`... format or what is provided in instructions
//      */
//     @Test
//     public void testCase01() throws InterruptedException {
//         System.out.println("Start Test case: testCase01");

//         w.openWebsite("https://www.flipkart.com/");
//         w.searchItem("Washing Machine");
//         w.sortBy("Popularity");

//         Thread.sleep(3000); // wait for items to load

//         List<WebElement> ratings = driver.findElements(By.cssSelector("._3LWZlK"));
//         int count = 0;

//         for (WebElement rating : ratings) {
//             double rate = w.extractNumeric(rating.getText());
//             if (rate > 0 && rate <= 4.0) {
//                 count++;
//             }
//         }

//         System.out.println("Number of items with rating <= 4 stars: " + count);
//         System.out.println("End Test case: testCase01");
//     }

//     // testCase02: iPhone → print titles & discounts > 17%
//     @Test
//     public void testCase02() throws InterruptedException {
//         System.out.println("Start Test case: testCase02");

//         w.openWebsite("https://www.flipkart.com/");
//         w.searchItem("iPhone");

//         Thread.sleep(3000);

//         List<WebElement> titles = driver.findElements(By.cssSelector("._4rR01T, .s1Q9rs"));
//         List<WebElement> discounts = driver.findElements(By.xpath("//div[contains(text(), '% off')]"));

//         for (int i = 0; i < discounts.size(); i++) {
//             double discount = w.extractNumeric(discounts.get(i).getText());
//             if (discount > 17) {
//                 String title = (i < titles.size()) ? titles.get(i).getText() : "N/A";
//                 System.out.println(title + " - " + discount + "% off");
//             }
//         }

//         System.out.println("End Test case: testCase02");
//     }

//     // testCase03: Coffee Mug → filter 4★ & above → top 5 by reviews
//     @Test
//     public void testCase03() throws InterruptedException {
//         System.out.println("Start Test case: testCase03");

//         w.openWebsite("https://www.flipkart.com/");
//         w.searchItem("Coffee Mug");

//         Thread.sleep(2000);

//         // Click 4★ & above filter
//         w.clickElement(By.xpath("//div[@title='4★ & above']"));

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

//         System.out.println("End Test case: testCase03");
//     }

     
//     /*
//      * Do not change the provided methods unless necessary, they will help in automation and assessment
//      */
//     @BeforeTest
//     public void startBrowser()
//     {
//         System.setProperty("java.util.logging.config.file", "logging.properties");

//         // NOT NEEDED FOR SELENIUM MANAGER
//         // WebDriverManager.chromedriver().timeout(30).setup();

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
//     public void endTest()
//     {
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

    // ----------------------- Test Case 1 ------------------------
    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Start Test Case 1 - Look for high rated Washing Machines");

        w.openWebsite("https://www.flipkart.com/");
        w.searchItem("Washing Machine");
        w.sortBy("Popularity");

        // Wait for items to load properly
        Thread.sleep(3000);

        List<WebElement> ratings = driver.findElements(By.cssSelector("._3LWZlK"));
        int lowRatedCount = 0;

        for (WebElement rating : ratings) {
            double rate = w.extractNumeric(rating.getText());
            if (rate > 0 && rate <= 4.0) {
                lowRatedCount++;
            }
        }

        System.out.println("Got 4 star and lower rated products: " + lowRatedCount);
        System.out.println("End Test Case 1\n");
    }

    // ----------------------- Test Case 2 ------------------------
    @Test
    public void testCase02() throws InterruptedException {
        System.out.println("Start Test Case 2 - Look for phones with certain discount");

        w.openWebsite("https://www.flipkart.com/");
        w.searchItem("iPhone");
        Thread.sleep(3000);

        List<WebElement> titles = driver.findElements(By.cssSelector("._4rR01T, .s1Q9rs"));
        List<WebElement> discounts = driver.findElements(By.xpath("//div[contains(text(), '% off')]"));

        int count = 0;
        for (int i = 0; i < discounts.size(); i++) {
            double discount = w.extractNumeric(discounts.get(i).getText());
            if (discount > 17) {
                String title = (i < titles.size()) ? titles.get(i).getText() : "N/A";
                System.out.println(title + " - " + discount + "% off");
                count++;
            }
        }

        System.out.println("Got discounts for the phones: " + count);
        System.out.println("End Test Case 2\n");
    }

    // ----------------------- Test Case 3 ------------------------
    @Test
    public void testCase03() throws InterruptedException {
        System.out.println("Start Test Case 3 - Look for coffee mugs with certain discount");

        w.openWebsite("https://www.flipkart.com/");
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
            String review = reviews.get(i).getText();
            String imageUrl = (i < images.size()) ? images.get(i).getAttribute("src") : "N/A";
            System.out.println((i + 1) + ". " + title + " | Reviews: " + review + " | Image: " + imageUrl);
        }

        System.out.println("End Test Case 3\n");
    }

    // ----------------------- Setup and Teardown ------------------------
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");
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
