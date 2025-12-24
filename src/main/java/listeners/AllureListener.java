package listeners;

import drivers.DriverFactory;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class AllureListener  {

    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] screenshot() {
        if (DriverFactory.getDriver() == null) return new byte[0];
        return ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "Page Source", type = "text/html")
    public static String pageSource() {
        if (DriverFactory.getDriver() == null) return "";
        return DriverFactory.getDriver().getPageSource();
    }
}
