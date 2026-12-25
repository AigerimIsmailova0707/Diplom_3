package api;

import config.Urls;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserClient {

    @Step("API: создать пользователя")
    public String create(User user) {
        Response response = given()
                .baseUri(Urls.BASE_URL)
                .contentType("application/json")
                .body(user)
                .post("/api/auth/register");
        return response.path("accessToken");
    }

    @Step("API: получить токен пользователя")
    public String login(User user) {
        LoginRequest loginRequest = new LoginRequest(user.getEmail(), user.getPassword());
        Response response = given()
                .baseUri(Urls.BASE_URL)
                .contentType("application/json")
                .body(loginRequest)
                .post("/api/auth/login");
        return response.path("accessToken");
    }

    @Step("API: удалить пользователя")
    public void delete(String accessToken) {
        if (accessToken == null) {
            return;
        }
        given()
                .baseUri(Urls.BASE_URL)
                .header("Authorization", accessToken)
                .delete("/api/auth/user");
    }
}