import com.codeborne.selenide.logevents.SelenideLogger;
import dataMap.WebSteps;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

public class AllureTestWithWebSteps {
    private static final String repo = "emperio55/hw3_demoqa";
    private static final int issue = 1;

    @Test
    public void annotatedStepsTest(){
        SelenideLogger.addListener("allure", new AllureSelenide());
        WebSteps steps = new WebSteps();

        steps.openMainPage();
        steps.searchRepository(repo);
        steps.clickOnRepositoryLink(repo);
        steps.openIssueTab();
        steps.checkIssue(issue);

    }
}
