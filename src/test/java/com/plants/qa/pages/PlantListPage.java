package com.plants.qa.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

import static com.plants.qa.config.TestConfig.getBaseUrl;

public class PlantListPage extends PageObject {

    public PlantListPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "input[name='name'], input[placeholder*='Search'], #search, .search-input")
    private WebElementFacade searchField;

    @FindBy(xpath = "//button[contains(text(),'Search')] | //input[@value='Search'] | //*[contains(@class,'btn-search')]")
    private WebElementFacade searchButton;

    @FindBy(css = "select[name='category'], select[id='category'], .category-filter, [data-testid='category-filter']")
    private WebElementFacade categoryDropdown;

    @FindBy(xpath = "//button[contains(text(),'Add a Plant')] | //a[contains(text(),'Add a Plant')] | //*[contains(@class,'add-plant')] | //*[@data-testid='add-plant']")
    private WebElementFacade addPlantButton;

    @FindBy(css = "table tbody tr, .plant-row, [data-testid='plant-row']")
    private List<WebElementFacade> plantRows;

    @FindBy(xpath = "//*[contains(@class,'no-plants') or contains(@class,'empty-state') or @data-testid='no-plants'] | //*[contains(text(),'No plants found')]")
    private WebElementFacade noPlantsMessage;

    @FindBy(xpath = "//th[@data-sort='price'] | //th[contains(.,'Price')] | //*[contains(@class,'price-column')]")
    private WebElementFacade priceColumnHeader;

    private static final By PLANT_NAME_IN_ROW = By.cssSelector("td:nth-child(1), .plant-name, [data-testid='plant-name']");
    private static final By LOW_BADGE = By.xpath(".//span[contains(@class,'badge') and contains(text(),'Low')] | .//*[@data-testid='low-badge'] | .//*[contains(@class,'low') and contains(text(),'Low')]");
    private static final By EDIT_ACTION = By.xpath(".//a[contains(text(),'Edit')] | .//button[contains(text(),'Edit')]");
    private static final By DELETE_ACTION = By.xpath(".//a[contains(text(),'Delete')] | .//button[contains(text(),'Delete')]");

    public void openPlantListPage() {
        getDriver().get(getBaseUrl() + "/ui/plants");
    }

    public void enterSearchTerm(String term) {
        searchField.type(term);
    }

    public void clickSearch() {
        if (searchButton.isPresent() && searchButton.isVisible()) {
            searchButton.click();
        } else {
            searchField.submit();
        }
    }

    public void clearSearch() {
        searchField.clear();
        clickSearch();
    }

    public void openCategoryDropdown() {
        categoryDropdown.click();
    }

    public void selectCategory(String categoryName) {
        categoryDropdown.selectByVisibleText(categoryName);
    }

    public void selectAllCategories() {
        categoryDropdown.selectByVisibleText("All Categories");
    }

    public boolean isAddPlantButtonVisible() {
        return addPlantButton.isPresent() && addPlantButton.isVisible();
    }

    public void clickAddPlant() {
        addPlantButton.click();
    }

    public List<String> getDisplayedPlantNames() {
        return plantRows.stream()
                .map(row -> {
                    WebElementFacade nameCell = row.find(PLANT_NAME_IN_ROW);
                    return nameCell.isPresent() ? nameCell.getText().trim() : "";
                })
                .filter(name -> !name.isEmpty())
                .collect(Collectors.toList());
    }

    public boolean isNoPlantsMessageDisplayed() {
        if (noPlantsMessage.isPresent() && noPlantsMessage.isVisible()) {
            return noPlantsMessage.getText().contains("No plants found");
        }
        return getDriver().findElements(By.xpath("//*[contains(text(),'No plants found')]")).stream()
                .anyMatch(org.openqa.selenium.WebElement::isDisplayed);
    }

    public void clickPriceColumnHeader() {
        priceColumnHeader.click();
    }

    public boolean isSortAscending() {
        String attr = priceColumnHeader.getAttribute("aria-sort");
        if (attr != null) return "ascending".equalsIgnoreCase(attr);
        String html = priceColumnHeader.getAttribute("outerHTML");
        return html != null && (html.contains("↑") || html.contains("asc"));
    }

    public boolean isSortDescending() {
        String attr = priceColumnHeader.getAttribute("aria-sort");
        if (attr != null) return "descending".equalsIgnoreCase(attr);
        String html = priceColumnHeader.getAttribute("outerHTML");
        return html != null && (html.contains("↓") || html.contains("desc"));
    }

    public List<Double> getDisplayedPrices() {
        By priceCell = By.cssSelector("td.price, td:nth-child(3), [data-testid='plant-price']");
        return plantRows.stream()
                .map(row -> {
                    if (!row.find(priceCell).isPresent()) return null;
                    String text = row.find(priceCell).getText().replaceAll("[^0-9.]", "");
                    try {
                        return Double.parseDouble(text);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .filter(p -> p != null)
                .collect(Collectors.toList());
    }

    public boolean isLowBadgeVisibleForPlant(String plantName) {
        for (WebElementFacade row : plantRows) {
            WebElementFacade nameEl = row.find(PLANT_NAME_IN_ROW);
            if (nameEl.isPresent() && nameEl.getText().trim().equalsIgnoreCase(plantName)) {
                return row.find(LOW_BADGE).isPresent() && row.find(LOW_BADGE).isVisible();
            }
        }
        return false;
    }

    public boolean isEditActionVisible() {
        if (plantRows.isEmpty()) return false;
        return plantRows.get(0).find(EDIT_ACTION).isPresent() && plantRows.get(0).find(EDIT_ACTION).isVisible();
    }

    public boolean isDeleteActionVisible() {
        if (plantRows.isEmpty()) return false;
        return plantRows.get(0).find(DELETE_ACTION).isPresent() && plantRows.get(0).find(DELETE_ACTION).isVisible();
    }

    public boolean isOnPlantListPage() {
        return getDriver().getCurrentUrl().contains("/ui/plants") && !getDriver().getCurrentUrl().contains("/add");
    }

    public int getPlantRowCount() {
        return plantRows.size();
    }
}
