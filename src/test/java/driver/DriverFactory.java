package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

/**
 * Браузер выбирается параметром -Dbrowser=chrome (по умолчанию) или -Dbrowser=yandex.
 * Для Яндекс Браузера: драйвер лежит в drivers/yandexdriver.exe (или -Dyandex.driver=путь),
 * сам браузер ищется в %LOCALAPPDATA%\Yandex\YandexBrowser\Application\browser.exe
 * (или -Dyandex.binary=путь).
 */
public class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        String browser = System.getProperty("browser", "chrome");
        if ("yandex".equalsIgnoreCase(browser)) {
            return createYandex();
        }
        return new ChromeDriver(baseOptions());
    }

    private static WebDriver createYandex() {
        String driverPath = System.getProperty("yandex.driver", "drivers/yandexdriver.exe");
        String binaryPath = System.getProperty("yandex.binary",
                System.getenv("LOCALAPPDATA") + "\\Yandex\\YandexBrowser\\Application\\browser.exe");

        ChromeDriverService service = new ChromeDriverService.Builder()
                .usingDriverExecutable(new File(driverPath))
                .build();
        ChromeOptions options = baseOptions();
        options.setBinary(binaryPath);
        return new ChromeDriver(service, options);
    }

    private static ChromeOptions baseOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080");
        return options;
    }
}
