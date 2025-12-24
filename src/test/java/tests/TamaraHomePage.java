package tests;

import org.testng.annotations.Test;
import pages.HomePage;


public class TamaraHomePage extends BaseTest{


    @Test
    public void test1() {

        HomePage homePage =new HomePage(driver);
        homePage.search("Dubai");
        homePage.verifyHeading();


    }

}
