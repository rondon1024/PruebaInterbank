package com.example.serenity.ui;

import net.serenitybdd.screenplay.targets.Target;

public class ProductPageUI {

    public static final Target PRODUCT_LINK = Target.the("Product link")
            .locatedBy("//h3[text()='{0}']/ancestor::a");

    public static final Target SIZE_OPTION = Target.the("Size option")
            .locatedBy("//label[contains(.,'{0}')]/input | //button[contains(.,'{0}')]");

    public static final Target ADD_TO_CART_BUTTON = Target.the("Add to cart button")
            .locatedBy("button.add-to-cart, button[class*='add-to-cart'], button.cart-button");
}
