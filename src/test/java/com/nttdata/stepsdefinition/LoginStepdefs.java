package com.nttdata.stepsdefinition;

import com.nttdata.steps.*;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class LoginStepdefs {
    private WebDriver driver;
    private InventorySteps inventorySteps(WebDriver driver) { return new InventorySteps(driver); }
    private HummingbirdSteps hummingbirdSteps(WebDriver driver) { return new HummingbirdSteps(driver); }
    private PopupSteps popupSteps(WebDriver driver) { return new PopupSteps(driver); }
    private CarritoSteps carritoSteps(WebDriver driver) { return new CarritoSteps(driver); }
    @Dado("estoy en la pagina de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store/pe/iniciar-sesion?back=https%3A%2F%2Fqalab.bensg.com%2Fstore%2Fpe%2F");
        screenShot();
    }

    @Y("me logueo con mi usuario: {string} y contraseña: {string}")
    public void meLogueoConMiUsuarioYContraseña(String user, String password) {
        /*try {
            LoginSteps loginSteps = new LoginSteps(driver);
            loginSteps.typeUser(user);
            loginSteps.typePassword(password);
            loginSteps.login();
            screenShot();
        } catch (Exception e){
            System.out.println("Credenciales invalidas");
            screenShot();
            if (driver != null) {
                driver.quit();
            }
            //driver.close();
            Assert.fail("Error en el login. ");
        }*/
        LoginSteps loginSteps = new LoginSteps(driver);
        loginSteps.typeUser(user);
        loginSteps.typePassword(password);
        loginSteps.login();
        boolean loginExitoso = loginSteps.validarLogin();
        screenShot();
        if (!loginExitoso){
            Assert.fail("El login fallo con las credenciales proporcionadas");
        }
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String category, String sub_category) {
        boolean categoria = inventorySteps(driver).elegirCategoria(category,sub_category);
        screenShot();
        if (!categoria){
            Assert.fail("No se encontro la categoria. " + category);
        }
        /*try{
            inventorySteps(driver).elegirCategoria(category,sub_category);
            screenShot();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }*/
    }

    @Y("agrego {int} unidades del primer producto del carrito")
    public void agregoUnidadesDelPrimerProductoDelCarrito(int cantidad) {
        hummingbirdSteps(driver).aumentarCantidad(cantidad);
        hummingbirdSteps(driver).anadirCarrito();
        screenShot();
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        Assertions.assertTrue(hummingbirdSteps(driver).validarPopup(),"El popup de la confirmación no aparece");
        screenShot();
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        Assertions.assertTrue(hummingbirdSteps(driver).validarMontoTotal(2));
        screenShot();
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        popupSteps(driver).finalizarCompra();
        screenShot();
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        String titulo = carritoSteps(driver).getTitleCarrito();
        System.out.println("El titulo del carrito es "+titulo);
        Assertions.assertEquals("CARRITO",titulo);
        screenShot();
    }

    @Y("vuelvo a validar el calculo del precio del carrito")
    public void vuelvoAValidarElCalculoDelPrecioDelCarrito() {
        double montoCarrito = carritoSteps(driver).obtenerMontoTotalCarrito();
        Assertions.assertEquals(38.24,montoCarrito);
        screenShot();
    }
}
