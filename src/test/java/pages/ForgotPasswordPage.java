package pages;

import config.Urls;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {

    private final By loginLink = By.xpath("//a[@href='/login']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу восстановления пароля")
    public ForgotPasswordPage open() {
        driver.get(Urls.FORGOT_PASSWORD);
        return this;
    }

    @Step("Нажать «Войти» в форме восстановления пароля")
    public void clickLoginLink() {
        click(loginLink);
    }
}
