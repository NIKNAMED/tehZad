package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Map;

public class ApiUtils {
    private static final Logger logger = LogManager.getLogger(ApiUtils.class);
    private static final String BASE_URL = "https://demoqa.com";

    public static void createUser(String username, String password) {
        logger.info("Создаем пользователя через API: {}", username);
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body("{\"userName\":\"" + username + "\", \"password\":\"" + password + "\"}")
                .post(BASE_URL + "/Account/v1/User")
                .then().extract().response();
        logger.info("Ответ API: {}", response.getStatusCode());
    }

    public static List<String> getBookTitlesFromAPI() {
        logger.info("Получаем список книг через API");
        Response response = RestAssured.get(BASE_URL + "/BookStore/v1/Books");
        return response.jsonPath().getList("books.title");
    }
}
