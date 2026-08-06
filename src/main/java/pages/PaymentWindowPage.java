package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PaymentWindowPage {


    private WebDriver driver;
    private WebDriverWait wait;
    public void switchToPaymentFrame() {

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe.payment-widget-iframe")
        ));

    }



    // Локаторы окна оплаты


    // сумма
    private By paymentAmount =
            By.xpath("//span[contains(text(),'BYN')]");



    // информация об оплате и телефоне
    private By paymentInfo =
            By.xpath("//span[contains(text(),'Оплата:')]");



    // поля карты

    private By cardNumberLabel =
            By.xpath("//label[contains(text(),'Номер карты')]");


    private By expirationDate =
            By.xpath("//input[@placeholder='ММ / ГГ']");


    private By cvcLabel =
            By.xpath("//label[contains(text(),'CVC')]");


    private By cardHolderLabel =
            By.xpath("//label[contains(text(),'Имя и фамилия на карте')]");



    // иконки карт

    private By paymentIcons =
            By.cssSelector(".cards-brands__container img");




    public PaymentWindowPage(WebDriver driver){

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

    }




    // Получить сумму

    public String getPaymentAmount(){

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentAmount)
        ).getText();

    }



    // Получить информацию об оплате

    public String getPaymentInfo() {

        return driver.findElement(paymentInfo)
                .getText();

    }



    // Проверка надписи "Номер карты"

    public String getCardNumberLabel(){

        return driver.findElement(cardNumberLabel)
                .getText();

    }



    // Проверка placeholder даты

    public String getExpirationPlaceholder(){

        return driver.findElement(expirationDate)
                .getAttribute("placeholder");

    }




    // Проверка CVC

    public String getCvcLabel(){

        return driver.findElement(cvcLabel)
                .getText();

    }



    // Проверка держателя карты

    public String getCardHolderLabel(){

        return driver.findElement(cardHolderLabel)
                .getText();

    }



    // Количество иконок

    public int getPaymentIconsCount() {

        List<WebElement> icons = driver.findElements(paymentIcons);

        for (WebElement icon : icons) {
            System.out.println(icon.getAttribute("src"));
        }

        return icons.size();
    }

}
