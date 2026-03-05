
package pages;

import framework.base.BasePage;
import framework.elements.Button;
import framework.elements.Label;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;

public class WikiMainPage extends BasePage {
    private static String wikiMainPage = "Главная страница WIKI";
    private static Label wikiMainPageLabel = new Label(By.xpath("//div[@class='hiro-container-content']//h1[@class='n-h1']"),
            "Лэйбл проверки главной страницы");
    private static Button cookieOkButton = new Button(By.xpath("//button[@id='cookie-agree']"),
            "Кнопка принятия куки");

    public WikiMainPage() {
        super(wikiMainPageLabel, wikiMainPage);
    }

    public void clickCookiesButton() {
        try {
            cookieOkButton.waitDisplayedAndClick();
        } catch (NoSuchElementException e) {
            System.out.println("Окно с куками не отображается.");
        } catch (TimeoutException e) {
            System.out.println();
        } catch (Exception e) {
            System.out.println("Произошла ошибка при попытке нажать на кнопку куки: " + e.getMessage());
        }
    }



}
