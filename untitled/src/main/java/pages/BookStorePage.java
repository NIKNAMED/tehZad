package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import static com.codeborne.selenide.Selenide.*;

import java.util.List;
import java.util.stream.Collectors;

public class BookStorePage {
    private static final Logger logger = LogManager.getLogger(BookStorePage.class);
    private final ElementsCollection bookTitles = $$(".rt-tbody .rt-tr-group .rt-td a"); // Селектор для названий книг

    public void openBookStorePage() {
        logger.info("Открываем страницу Book Store");
        open("https://demoqa.com/books");
    }

    public List<String> getBookTitlesFromUI() {
        logger.info("Получаем список названий книг из UI");
        return bookTitles.stream()
                .map(SelenideElement::getText)
                .collect(Collectors.toList());
    }
}
