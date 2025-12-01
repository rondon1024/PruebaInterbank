package com.example.serenity.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage {
    public static final Target HEADER = Target.the("site header").located(By.cssSelector("header"));
    public static final Target MEN_ITEMS = Target.the("men's outerwear link").located(By.linkText("Men's Outerwear"));
    public static final Target PRODUCT_TILE = Target.the("product tile").located(By.cssSelector(".product-item"));
    public static final Target CART_ICON = Target.the("cart icon").located(By.cssSelector("a[class*='cart']"));
    // los selectores
}
