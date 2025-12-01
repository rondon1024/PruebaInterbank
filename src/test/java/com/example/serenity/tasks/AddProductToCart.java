package com.example.serenity.tasks;

import com.example.serenity.ui.ProductPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;



import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class AddProductToCart implements Task {

    private final String productName;
    private final String size;

    public AddProductToCart(String productName, String size) {
        this.productName = productName;
        this.size = size;
    }

    public static AddProductToCart called(String productName, String size) {
        return new AddProductToCart(productName, size);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // 1. Seleccionar producto
        actor.attemptsTo(
                WaitUntil.the(ProductPageUI.PRODUCT_LINK.of(productName), isClickable())
                        .forNoMoreThan(10).seconds(),
                Click.on(ProductPageUI.PRODUCT_LINK.of(productName))
        );

        // 2. Seleccionar talla
        actor.attemptsTo(
                WaitUntil.the(ProductPageUI.SIZE_OPTION.of(size), isClickable())
                        .forNoMoreThan(5).seconds(),
                Click.on(ProductPageUI.SIZE_OPTION.of(size))
        );

        // 3. Agregar al carrito
        actor.attemptsTo(
                WaitUntil.the(ProductPageUI.ADD_TO_CART_BUTTON, isClickable())
                        .forNoMoreThan(5).seconds(),
                Click.on(ProductPageUI.ADD_TO_CART_BUTTON)
        );
    }
}
