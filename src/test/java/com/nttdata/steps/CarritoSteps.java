package com.nttdata.steps;

import com.nttdata.page.CarritoPage;
import org.openqa.selenium.WebDriver;

public class CarritoSteps {
    private WebDriver driver;
    public CarritoSteps(WebDriver driver){ this.driver = driver; }
    public String getTitleCarrito(){ return this.driver.findElement(CarritoPage.tituloCarrito).getText(); }
    public double obtenerMontoTotalCarrito(){
        String monto = driver.findElement(CarritoPage.validarTotalCarrito).getText().replace("S/","").trim();
        //String montoLimpio = monto.replace("\n"," ").replaceAll("[^0-9.]", "").replaceFirst("^\\.", "");
        System.out.println("El monto total en la interfaz carrito es " + monto);
        return Double.parseDouble(monto);
    }
}
