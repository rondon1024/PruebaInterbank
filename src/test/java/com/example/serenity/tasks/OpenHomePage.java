package com.example.serenity.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import com.example.serenity.ui.HomePage;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenHomePage implements Task {

    private final String url;

    public OpenHomePage(String url) {
        this.url = url;
    }

    public static OpenHomePage at(String url) {
        return new OpenHomePage(url);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(url),
                WaitUntil.the(HomePage.HEADER, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
