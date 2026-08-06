package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MtsPaymentPage {


    private WebDriver driver;
    private WebDriverWait wait;



    private By cookieButton =
            By.xpath("//button[text()='Отклонить']");


    private By paymentTitle =
            By.xpath("//h2[contains(.,'Онлайн пополнение')]");


    private By connectionTab =
            By.xpath("//button[.//span[text()='Услуги связи']]");

    private By continueButton =
            By.xpath("//button[contains(text(),'Продолжить')]");



    private By paymentOptions =
            By.cssSelector(".select__option");



    private By phoneField =
            By.id("connection-phone");


    private By sumField =
            By.id("connection-sum");

    private By phoneInput =
            By.id("connection-phone");

    private By sumInput =
            By.id("connection-sum");





    public MtsPaymentPage(WebDriver driver){

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

    }



    public void open(){

        driver.get("https://www.mts.by");

    }

    public void clickContinue(){

        wait.until(
                ExpectedConditions.elementToBeClickable(continueButton)
        ).click();

    }



    public void acceptCookies(){

        wait.until(
                ExpectedConditions.elementToBeClickable(cookieButton)
        ).click();

    }



    public void scrollToPaymentBlock(){

        WebElement title =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(paymentTitle)
                );


        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView(true);",
                        title
                );

    }


    public void openConnectionTab(){

        wait.until(
                ExpectedConditions.elementToBeClickable(connectionTab)
        ).click();

    }

    public void openPaymentBlock(){

        open();

        acceptCookies();

        scrollToPaymentBlock();

        openConnectionTab();

    }


    public List<String> getPaymentOptions(){

        wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(paymentOptions)
        );


        List<WebElement> options =
                driver.findElements(paymentOptions);


        return options.stream()
                .map(WebElement::getText)
                .toList();

    }


    public String getPhonePlaceholder(){

        return driver.findElement(phoneField)
                .getAttribute("placeholder");

    }



    public String getSumPlaceholder(){

        return driver.findElement(sumField)
                .getAttribute("placeholder");

    }



    public String getPaymentTitle(){

        return driver.findElement(paymentTitle)
                .getText();

    }
    public void enterPhone(String phone){

        driver.findElement(phoneField)
                .sendKeys(phone);

    }



    public void enterSum(String sum){

        driver.findElement(sumField)
                .sendKeys(sum);

    }



}