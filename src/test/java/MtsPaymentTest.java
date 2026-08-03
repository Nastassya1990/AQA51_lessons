import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.JavascriptExecutor;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;



public class MtsPaymentTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {

        ChromeOptions options = new ChromeOptions();

        driver = new ChromeDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.mts.by");

        WebElement cookieButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Отклонить']")
                )
        );

        cookieButton.click();
    }

    @Test
    void checkPaymentBlockTitleTest() {


        WebElement title = driver.findElement(
                By.xpath("//h2[contains(text(),'Онлайн пополнение')]")
        );
        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView(true);",
                        title
                );
        System.out.println("Наш текст: " + title.getText());

        assertEquals(
                "ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ",
                title.getText().replace("\n", " ")
        );


    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void checkPaymentLogosTest() {


        List<WebElement> logos = driver.findElements(
                By.cssSelector(".pay__partners img")
        );


        assertEquals(
                5,
                logos.size()
        );


        for (WebElement logo : logos) {

            assertTrue(
                    logo.isDisplayed()
            );

        }

    }

    @Test
    void checkMoreDetailsLinkTest() {
        WebElement title = driver.findElement(
                By.xpath("//*[@id='pay-section']/div/div/div[2]/section/div/h2")
        );

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView(true);",
                        title
                );
        WebElement moreDetails = driver.findElement(
                By.linkText("Подробнее о сервисе")
        );

        moreDetails.click();
        String currentUrl = driver.getCurrentUrl();

        assertEquals(
                "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/",
                currentUrl
        );

    }

    @Test
    void checkButtonAndSend() {
        WebElement title = driver.findElement(
                By.xpath("//*[@id='pay-section']/div/div/div[2]/section/div/h2")
        );

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView(true);",
                        title
                );
        WebElement phone = driver.findElement(
                By.id("connection-phone")
        );
        phone.sendKeys("297777777");

        WebElement sum = driver.findElement(
                By.id("connection-sum")
        );
        sum.sendKeys("10");

        WebElement continueButton = driver.findElement(
                By.xpath("//button[text()='Продолжить']")
        );
        continueButton.click();

    }

}

