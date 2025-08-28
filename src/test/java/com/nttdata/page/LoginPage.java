package com.nttdata.page;

import org.openqa.selenium.By;

public class LoginPage {
    public static By userInput = By.id("field-email");
    public static By passInput = By.id("field-password");
    public static By loginbtn = By.id("submit-login");
    public static By credencialesIncorrectas = By.cssSelector("li.alert.alert-danger");
}
