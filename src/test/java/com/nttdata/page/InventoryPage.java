package com.nttdata.page;

import org.openqa.selenium.By;

public class InventoryPage {
    public static By productsCategory(String category){
        return By.linkText(category);
    }
    public static By productsSubCategory(String subCategory){
        return By.linkText(subCategory);
    }
    public static By firstProduct = By.cssSelector("img[alt='Hummingbird printed t-shirt']");
}
