package ui_tests.add_remove_elements.page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class AddElementPage {

    public AddElementPage() {}

    public static AddElementPage open(String url) {
        Selenide.open(url);
        return new AddElementPage();
    }

    private SelenideElement addElementButton() {
        return $("div.example button");
    }

    private SelenideElement deleteElementButton(Integer number) {
        return $(By.xpath("//div[@id='elements']//button[%d]".formatted(number)));
    }

    public AddElementPage clickAddButton() {
        addElementButton().click();
        return this;
    }

    public AddElementPage clickDeleteButton(Integer number) {
        deleteElementButton(number).click();
        return this;
    }
}
