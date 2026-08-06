package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MtsPaymentPage;
import pages.PaymentWindowPage;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MtsPaymentTest {
    private WebDriver driver;
    private MtsPaymentPage paymentPage;


    @BeforeEach
    void setUp() {

        driver = new ChromeDriver();

        paymentPage = new MtsPaymentPage(driver);

    }


    @Test
    void checkTitleTest() {


        paymentPage.openPaymentBlock();


        assertEquals(
                "Номер телефона",
                paymentPage.getPhonePlaceholder()
        );


        assertEquals(
                "Сумма",
                paymentPage.getSumPlaceholder()
        );

    }


    @Test
    void checkPaymentOptionsTest() {

        paymentPage.openPaymentBlock();

        List<String> actualOptions =
                paymentPage.getPaymentOptions();


        assertEquals(
                List.of(
                        "Услуги связи",
                        "Домашний интернет",
                        "Рассрочка",
                        "Задолженность"
                ),
                actualOptions
        );
    }

    @Test
    void checkPaymentWindowTest() throws InterruptedException {


        paymentPage.openPaymentBlock();


        paymentPage.enterPhone("297777777");

        paymentPage.enterSum("10");

        paymentPage.clickContinue();

        PaymentWindowPage paymentWindow = new PaymentWindowPage(driver);

        paymentWindow.switchToPaymentFrame();


        assertEquals(
                "10.00 BYN",
                paymentWindow.getPaymentAmount()
        );

        System.out.println("'" + paymentWindow.getPaymentInfo() + "'");


        String actual = paymentWindow.getPaymentInfo();

        System.out.println("-----");
        System.out.println(actual);
        System.out.println("-----");

        assertEquals(
                "Оплата: Услуги связи Номер:375297777777",
                actual
        );

        assertEquals(
                "Номер карты",
                paymentWindow.getCardNumberLabel()
        );


        assertEquals(
                "ММ / ГГ",
                paymentWindow.getExpirationPlaceholder()
        );


        assertEquals(
                "CVC",
                paymentWindow.getCvcLabel()
        );


        assertEquals("Имя и фамилия на карте", paymentWindow.getCardHolderLabel());


        assertEquals(
                5,
                paymentWindow.getPaymentIconsCount()
        );

    }


    @AfterEach
    void tearDown() {

        if (driver != null) {

            driver.quit();

        }

    }
}


