package tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    private MainPage mainPage;

    @Before
    public void openMainPage() {
        mainPage = new MainPage(driver).open();
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void goToBuns() {
        mainPage.clickTab(MainPage.SAUCES);
        mainPage.clickTab(MainPage.BUNS);
        assertTrue(mainPage.isTabActive(MainPage.BUNS));
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void goToSauces() {
        mainPage.clickTab(MainPage.SAUCES);
        assertTrue(mainPage.isTabActive(MainPage.SAUCES));
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void goToFillings() {
        mainPage.clickTab(MainPage.FILLINGS);
        assertTrue(mainPage.isTabActive(MainPage.FILLINGS));
    }
}
