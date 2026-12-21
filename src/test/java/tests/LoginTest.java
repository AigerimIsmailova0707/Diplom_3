package tests;

import api.User;
import api.UserClient;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private User user;
    private String accessToken;

    @Before
    public void createUser() {
        user = User.random();
        accessToken = userClient.create(user);
    }

    @After
    public void deleteUser() {
        userClient.delete(accessToken);
    }

    private void loginAndCheck() {
        new LoginPage(driver).login(user.getEmail(), user.getPassword());
        assertTrue("После входа на главной должна быть кнопка «Оформить заказ»",
                new MainPage(driver).isOrderButtonVisible());
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    public void loginFromMainPageButton() {
        new MainPage(driver).open().clickLoginButton();
        loginAndCheck();
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    public void loginFromPersonalAccount() {
        new MainPage(driver).open().clickPersonalAccount();
        loginAndCheck();
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginFromRegisterForm() {
        new RegisterPage(driver).open().clickLoginLink();
        loginAndCheck();
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginFromForgotPasswordForm() {
        new ForgotPasswordPage(driver).open().clickLoginLink();
        loginAndCheck();
    }
}
