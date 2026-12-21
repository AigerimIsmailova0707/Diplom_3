package tests;

import api.User;
import api.UserClient;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import pages.LoginPage;
import pages.RegisterPage;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private User user;

    @After
    public void deleteUser() {
        if (user != null) {
            userClient.delete(userClient.login(user));
        }
    }

    @Test
    @DisplayName("Успешная регистрация")
    public void successfulRegistration() {
        user = User.random();
        new RegisterPage(driver).open().register(user.getName(), user.getEmail(), user.getPassword());

        assertTrue("После регистрации должна открыться страница входа",
                new LoginPage(driver).isOpened());
    }

    @Test
    @DisplayName("Ошибка при пароле короче 6 символов")
    public void shortPasswordShowsError() {
        RegisterPage registerPage = new RegisterPage(driver).open();
        registerPage.register("Test", "short_" + System.currentTimeMillis() + "@yandex.ru", "12345");

        assertTrue("Должна появиться ошибка «Некорректный пароль»",
                registerPage.isPasswordErrorVisible());
    }
}
