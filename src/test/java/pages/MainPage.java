package pages;

import config.Urls;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    public static final String BUNS = "Булки";
    public static final String SAUCES = "Соусы";
    public static final String FILLINGS = "Начинки";

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public MainPage open() {
        driver.get(Urls.MAIN);
        return this;
    }

    @Step("Нажать «Войти в аккаунт»")
    public void clickLoginButton() {
        click(loginButton);
    }

    @Step("Проверить, что видна кнопка «Оформить заказ»")
    public boolean isOrderButtonVisible() {
        return isVisible(orderButton);
    }

    @Step("Перейти на вкладку «{tabName}»")
    public void clickTab(String tabName) {
        click(By.xpath("//div[span[text()='" + tabName + "']]"));
    }

    @Step("Проверить, что вкладка «{tabName}» активна")
    public boolean isTabActive(String tabName) {
        By activeTab = By.xpath("//div[contains(@class,'current')]/span[text()='" + tabName + "']");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
