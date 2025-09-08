package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ApiUtils;
import static com.codeborne.selenide.Configuration.*;

public class LoginTest {
    private static final Logger logger = LogManager.getLogger(LoginTest.class);
    private LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        logger.info("Настройка теста: инициализация WebDriverManager и браузера");
        WebDriverManager.chromedriver().
                driverVersion("139.0.7258.155").
                setup();
        browser = "chrome";
        headless = false;
        loginPage = new LoginPage();
    }

    @Test
    public void testLogin() {
        String username = "testuser" + System.currentTimeMillis();
        String password = "TestPass123!";


        ApiUtils.createUser(username, password);


        loginPage.openLoginPage();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();


        Assert.assertTrue(loginPage.isLoggedIn(), "Пользователь не залогинен");
        logger.info("Тест логина прошел успешно");
    }
}
