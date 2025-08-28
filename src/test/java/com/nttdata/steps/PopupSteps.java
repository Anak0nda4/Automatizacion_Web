package com.nttdata.steps;

import com.nttdata.page.PopupPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PopupSteps {
    private WebDriver driver;
    public PopupSteps(WebDriver driver){ this.driver = driver; }
    public void finalizarCompra(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(PopupPage.finalizarCompra)).click();
    }
}
