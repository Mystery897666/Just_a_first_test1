import framework.DriverStart;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.VokaMainPage;
import pages.WikiMainPage;

public class BaseTest {
    protected WikiMainPage wikiMainPage;
    protected VokaMainPage vokaMainPage;

    @BeforeMethod
    public void setUp() {
        DriverStart.getInstance();
        wikiMainPage = new WikiMainPage();
        vokaMainPage = new VokaMainPage();
       // wikiMainPage.clickCookiesButton();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverStart.quit();
    }
}
