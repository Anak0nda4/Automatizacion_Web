package com.nttdata.steps;

import com.nttdata.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {
    private WebDriver driver;
    public LoginSteps(WebDriver driver) { this.driver = driver; }
    public void typeUser(String user){
        WebElement userInputElement = driver.findElement(LoginPage.userInput);
        userInputElement.sendKeys(user);
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.loginbtn));
    }
    public void typePassword(String password){
        this.driver.findElement(LoginPage.passInput).sendKeys(password);
    }
    public void login(){
        this.driver.findElement(LoginPage.loginbtn).click();
    }
    /*public void validarLogin(){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.credencialesIncorrectas));
            System.out.println("Credenciales invalidas. " + error.getText());
            driver.quit();
        } catch (Exception e){
            System.out.println("Login exitoso");
        }
    }*/
    public boolean validarLogin(){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.credencialesIncorrectas));
            System.out.println("Credenciales invalidas. " + error.getText());
            return false;
        } catch (Exception e){
            System.out.println("Login exitoso");
            return true;
        }
    }
}
