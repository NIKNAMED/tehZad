package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.BookStorePage;
import utils.ApiUtils;

import java.util.List;

import static com.codeborne.selenide.Configuration.browser;
import static com.codeborne.selenide.Configuration.headless;

public class BookStoreTest {
    private static final Logger logger = LogManager.getLogger(BookStoreTest.class);
    private BookStorePage bookStorePage;

    @BeforeClass
    public void setUp() {
        logger.info("Настройка теста: инициализация WebDriverManager и браузера");
        WebDriverManager.chromedriver().setup();
        browser = "chrome";
        headless = false;
        bookStorePage = new BookStorePage();
    }

    @Test
    public void testBookListMatch() {

        List<String> apiBooks = ApiUtils.getBookTitlesFromAPI();


        bookStorePage.openBookStorePage();
        List<String> uiBooks = bookStorePage.getBookTitlesFromUI();


        Assert.assertEquals(uiBooks, apiBooks, "Списки книг не совпадают");
        logger.info("Тест сравнения книг прошел успешно");
    }
}
