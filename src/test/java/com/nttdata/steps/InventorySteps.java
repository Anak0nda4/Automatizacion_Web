package com.nttdata.steps;

import com.nttdata.page.InventoryPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InventorySteps {
    private WebDriver driver;
    public InventorySteps(WebDriver driver){ this.driver = driver; }
    public boolean elegirCategoria(String category, String sub_category){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.productsCategory(category))).click();
            wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.productsSubCategory(sub_category))).click();
            wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.firstProduct)).click();
            return true;
        } catch (Exception e) {
            System.out.println("No se encontro la categoria");
            return false;
        }

    }
}
