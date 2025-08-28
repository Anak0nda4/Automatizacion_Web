package com.nttdata.page;

import org.openqa.selenium.By;

public class HummingbirdPage {
    public static By aumentarCantidad = By.cssSelector(".material-icons.touchspin-up");
    public static By colocarCantidad = By.id("quantity_wanted");
    public static By anadirCarrito = By.cssSelector("button.btn.btn-primary.add-to-cart");
    public static By validarPopup = By.id("myModalLabel");
    public static By precioPopup = By.cssSelector("p.product-price");
    public static By validarTotal = By.cssSelector("#blockcart-modal span.value");
}
