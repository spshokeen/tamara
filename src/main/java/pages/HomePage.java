package pages;

import base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class HomePage extends BasePage {



    @FindBy(xpath = "(//input[@placeholder='Weather in your city'])[1]")
    private WebElement searchText;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "  //input[@value='Dubai']")
    private WebElement searchedText;





    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }



    public void search(String text){
        searchText.click();
        searchText.sendKeys(text);
        Actions action = new Actions(driver);
        action.sendKeys(Keys.ENTER).perform();

    }

    public void verifyHeading(){
        Assert.assertTrue(searchedText.isDisplayed());
    }




}