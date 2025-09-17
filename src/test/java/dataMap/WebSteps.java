package dataMap;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static org.openqa.selenium.By.linkText;

public class WebSteps {
    @Step("Открыть главную страницу")
    public void openMainPage(){
        open("https://github.com/");
    };

     @Step("Поиск репозитория {repo}")
    public void SearchRepository(String repo){
         $(".header-search-button").click();
         $("#query-builder-test").sendKeys(repo);
         $("#query-builder-test").submit();
    };

     @Step("Клик по ссылке найденного репозитория {repo}")
    public void ClickOnRepositoryLink(String repo){
         $(linkText(repo)).click();
    };

    @Step("Переход во вкладку issue")
        public void OpenIssueTab(){
        $("#issues-tab").click();
    };

      @Step("Проверка наличие issue c номером {issue}")
        public void CheckIssue(int issue){
          $(withText("#" + issue)).should(exist);

      };
}
