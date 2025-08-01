import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.*;
import static org.openqa.selenium.By.linkText;

public class AllureTestWithListener {
    @Test
    void CheckLoadPageTest (){
        SelenideLogger.addListener("allure", new AllureSelenide());

        open("https://github.com/");

        $(".header-search-button").click();
        $("#query-builder-test").sendKeys("emperio55/hw3_demoqa");
        $("#query-builder-test").submit();
        $(linkText("emperio55/hw3_demoqa")).click();
        $("#issues-tab").click();
        $(withText("#1")).should(exist);
    }
}
