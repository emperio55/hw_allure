import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.Allure.step;
import static org.openqa.selenium.By.linkText;


public class AllureTestWithLambdaSteps {
    private static final String REPOSITORY = "emperio55/hw3_demoqa";
    private static final int ISSUE = 1;

    @Test
    void LambdaStepTest (){
        SelenideLogger.addListener("allure", new AllureSelenide());

        step("Открыть главную страницу", ()->{open("https://github.com/");
        });
        step("Поиск репозитория " + REPOSITORY, ()->{
            $(".header-search-button").click();
            $("#query-builder-test").sendKeys(REPOSITORY);
            $("#query-builder-test").submit();
        });
        step("Клик по ссылке найденного репозитория", ()->{
            $(linkText(REPOSITORY)).click();

        });
        step("Переход во вкладку issue", ()->{
            $("#issues-tab").click();

        });
        step("Проверка наличие issue c номером " + ISSUE, ()->{
            $(withText("#" + ISSUE)).should(exist);
        });
    }
}
