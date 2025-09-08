package pages;

import com.codeborne.selenide.SelenideElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    private static final Logger logger = LogManager.getLogger(LoginPage.class);
    private final SelenideElement usernameInput = $("#userName");
    private final SelenideElement passwordInput = $("#password");
    private final SelenideElement loginButton = $("#login");
    private final SelenideElement userNameLabel = $("#userName-value"); // После логина

    public void openLoginPage() {
        logger.info("Открываем страницу логина");
        open("https://demoqa.com/login");
    }

    public void enterUsername(String username) {
        logger.info("Вводим имя пользователя: {}", username);
        usernameInput.setValue(username);
    }

    public void enterPassword(String password) {
        logger.info("Вводим пароль: {}", password);
        passwordInput.setValue(password);
    }

    public void clickLogin() {
        logger.info("Нажимаем кнопку логина");
        loginButton.click();
    }

    public boolean isLoggedIn() {
        logger.info("Проверяем, залогинен ли пользователь");
        return userNameLabel.isDisplayed();
    }
}
