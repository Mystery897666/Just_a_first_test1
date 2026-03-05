import org.testng.Assert;
import org.testng.annotations.Test;

public class WikiMainPageTest extends BaseTest {

    @Test
    public void checkIsOnPageLocation() {
        Assert.assertTrue(wikiMainPage.isOnPage());
    }
}