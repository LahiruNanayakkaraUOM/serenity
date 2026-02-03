package com.plants.qa.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import static com.plants.qa.config.TestConfig.getBaseUrl;

public class AddPlantPage extends PageObject {

    public AddPlantPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "input[name='name'], #name, input[placeholder*='Plant name']")
    private WebElementFacade plantNameField;

    @FindBy(css = "select[name='category'], select[id='category'], .category-select")
    private WebElementFacade categorySelect;

    @FindBy(css = "input[name='price'], #price, input[type='number'][placeholder*='Price']")
    private WebElementFacade priceField;

    @FindBy(css = "input[name='quantity'], #quantity, input[placeholder*='Quantity']")
    private WebElementFacade quantityField;

    @FindBy(xpath = "//button[contains(text(),'Save')] | //*[contains(@class,'btn-save')]")
    private WebElementFacade saveButton;

    @FindBy(xpath = "//a[contains(text(),'Cancel')] | //button[contains(text(),'Cancel')] | //*[contains(@class,'btn-cancel')]")
    private WebElementFacade cancelButton;

    private static final By VALIDATION_MESSAGE = By.cssSelector(".invalid-feedback, .error-message, .help-block, [role='alert']");

    public void openAddPlantPage() {
        getDriver().get(getBaseUrl() + "/ui/plants/add");
    }

    public void enterPlantName(String name) {
        plantNameField.type(name);
    }

    public void selectSubCategory(String categoryName) {
        categorySelect.selectByVisibleText(categoryName);
    }

    public void enterPrice(String price) {
        priceField.type(price);
    }

    public void enterQuantity(String quantity) {
        quantityField.type(quantity);
    }

    public void clickSave() {
        saveButton.click();
    }

    public void clickCancel() {
        cancelButton.click();
    }

    public boolean isNameValidationErrorVisible() {
        boolean byField = plantNameField.find(VALIDATION_MESSAGE).isPresent();
        if (byField) return true;
        return getDriver().findElements(By.xpath("//*[contains(text(),'Plant name must be between 3 and 25 characters')]"))
                .stream().anyMatch(org.openqa.selenium.WebElement::isDisplayed);
    }

    public boolean isOnAddPlantPage() {
        return getDriver().getCurrentUrl().contains("/ui/plants/add");
    }
}
