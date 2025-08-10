package ui_tests.add_remove_elements;

import org.junit.jupiter.api.Test;
import ui_tests.add_remove_elements.page.AddElementPage;

public class AddElementTest {

    public static final String BASE_URI = "https://the-internet.herokuapp.com/add_remove_elements/";

    @Test
    void addOneElement() {
        AddElementPage.open(BASE_URI)
                .clickAddButton()
                .clickDeleteButton(1);
    }
}
