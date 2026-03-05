import framework.DriverStart;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.WikiMainPage;

public class BaseTest {
    protected WikiMainPage wikiMainPage;

    @BeforeMethod
    public void setUp() {
        DriverStart.getInstance();
        wikiMainPage = new WikiMainPage();
       // wikiMainPage.clickCookiesButton();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverStart.quit();
    }
}
