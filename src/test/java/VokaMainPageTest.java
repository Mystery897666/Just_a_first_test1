import framework.enums.MainVoka3DanimatinLeftSideMenu;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class VokaMainPageTest extends BaseTest {
    private static final String vokaMainPageText = ("VOKA: your partner in 3D scientific and medical visualization");

    @Test
    public void mainVokaPageVheck() {
        Assert.assertEquals(vokaMainPage.getMainPageTextFromLabel(), vokaMainPageText);
    }

    @Test
    public void checkLeftSide3DanimationButtonClick() {
        vokaMainPage.click3DanimationButton();

        // Получаем данные
        List<List<String>> actual = vokaMainPage.getFullMenuData();
        List<List<String>> expected = MainVoka3DanimatinLeftSideMenu.getExpectedData();

        // Добавляем вывод для себя:
        System.out.println("--- ДАННЫЕ С САЙТА ---");
        actual.forEach(row -> System.out.println("Пункт: " + row.get(0) + " | URL: " + row.get(1)));

        System.out.println("\n--- ОЖИДАЕМЫЕ ДАННЫЕ (ENUM) ---");
        expected.forEach(row -> System.out.println("Пункт: " + row.get(0) + " | URL: " + row.get(1)));

        // Сравниваем
        Assert.assertEquals(actual, expected, "Данные левого меню не совпадают!");
    }
    }




