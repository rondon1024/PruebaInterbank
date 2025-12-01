package com.example.serenity.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Checkout implements Task {

    public static Checkout proceed() {
        return new Checkout();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(By.cssSelector("a[class*='cart'], a[href*='cart']")),
                WaitUntil.the(By.cssSelector("button.checkout, form.checkout button"), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(By.cssSelector("button.checkout, form.checkout button"))
                // Los pasos adicionales para completar el formulario irían aquí (dirección, pago, etc.)
        );
    }
}
