package pages;

import config.Urls;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By passwordError = By.xpath("//p[text()='Некорректный пароль']");
    private final By loginLink = By.xpath("//a[@href='/login']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу регистрации")
    public RegisterPage open() {
        driver.get(Urls.REGISTER);
        return this;
    }

    @Step("Зарегистрироваться: {name}, {email}")
    public void register(String name, String email, String password) {
        type(nameInput, name);
        type(emailInput, email);
        type(passwordInput, password);
        click(registerButton);
    }

    @Step("Проверить ошибку «Некорректный пароль»")
    public boolean isPasswordErrorVisible() {
        return isVisible(passwordError);
    }

    @Step("Нажать «Войти» в форме регистрации")
    public void clickLoginLink() {
        click(loginLink);
    }
}
