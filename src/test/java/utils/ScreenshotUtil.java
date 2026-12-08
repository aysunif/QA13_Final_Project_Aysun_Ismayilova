package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public final class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "target/screenshots";

    private ScreenshotUtil() {
    }

    public static Path capture(WebDriver driver, String testName) {
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path targetDir = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(targetDir);
            Path target = targetDir.resolve(testName + "_" + System.currentTimeMillis() + ".png");
            Files.copy(source.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
            return target;
        } catch (IOException e) {
            throw new UncheckedIOException("Screenshot saxlanmadı: " + testName, e);
        }
    }
}
