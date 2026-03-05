package pages;

import framework.base.BasePage;
import framework.elements.Button;
import framework.elements.DropDownList;
import framework.elements.Label;
import org.openqa.selenium.By;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class VokaMainPage extends BasePage {
    private static String vokaMainPage = "Main VOKA page";
    private static Label vokaMainPageLabel = new Label(By.xpath("//div[@class='hiro-section-content']//h1[@class='main-h1']"),
            "Check label on main page");
    private static DropDownList animation3DleftSideMenuList = new DropDownList(By.xpath("//div[@class='atlas-list']"),
            "Left side drop down list of eD animation button in header ");
    private static Button animation3DleftSideMenuButton = new Button(By.xpath("//button[contains(@class, 'header-link')]//span[text()='3D animation']"),
            "3D animation button header menu");


    public VokaMainPage() {
        super(vokaMainPageLabel, vokaMainPage);
    }

    public String getMainPageTextFromLabel() {
        return vokaMainPageLabel.getTextFrom();
    }

    public void click3DanimationButton(){
        animation3DleftSideMenuButton.waitAndClick();
    }

    public List<List<String>> getFullMenuData() {
        return animation3DleftSideMenuList.getChildrenData("p", "a").stream()
                .map(row -> Arrays.asList(row[0], row[1]))
                .collect(Collectors.toList());
    }


}
