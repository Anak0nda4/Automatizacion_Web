package com.nttdata.steps;

import com.nttdata.page.HummingbirdPage;
import com.nttdata.page.InventoryPage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HummingbirdSteps {
    private WebDriver driver;
    public HummingbirdSteps(WebDriver driver){ this.driver = driver; }

    public void aumentarCantidad(int cantidad) {
        WebElement input = driver.findElement(HummingbirdPage.colocarCantidad);
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];",input, String.valueOf(cantidad));
    }
    public void anadirCarrito(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(HummingbirdPage.anadirCarrito)).click();
    }
    public boolean validarPopup(){
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
            wait.until(ExpectedConditions.visibilityOfElementLocated(HummingbirdPage.validarPopup));
            return true;
        } catch (TimeoutException e){
            return false;
        }
    }
    public boolean validarMontoTotal(int cantidadPolo){
        String precio = this.driver.findElement(HummingbirdPage.precioPopup).getText().replace("S/","").trim();
        double precioUnitario = Double.parseDouble(precio);
        double montoEsperado = precioUnitario * cantidadPolo;
        String monto = this.driver.findElement(HummingbirdPage.validarTotal).getText().replace("S/","").trim();
        System.out.println("Texto total bruto(Limpio). " + monto);
        double montoMostrado = Double.parseDouble(monto);
        return montoEsperado == montoMostrado;
    }
}
