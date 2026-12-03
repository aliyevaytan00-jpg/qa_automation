package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductListingPage {
    private static final String BASE_URL = "https://demowebshop.tricentis.com";
    private static final By PRODUCT_CARDS = By.cssSelector(".product-item");
    private static final By PRODUCT_NAME = By.cssSelector(".product-title a");
    private static final By PRODUCT_IMAGE = By.cssSelector(".picture a");
    private static final By PRODUCT_PRICE = By.cssSelector(".prices .actual-price, .prices .price:not(.old-price)");
    private static final By OLD_PRICE = By.cssSelector(".prices .old-price");
    private static final By SORT_DROPDOWN = By.id("products-orderby");

    private final WebDriver driver;

    public ProductListingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openBooks() {
        driver.get(BASE_URL + "/books");
    }

    public boolean isBooksListOpen() {
        return driver.getCurrentUrl().contains("/books") && !driver.findElements(PRODUCT_CARDS).isEmpty();
    }

    public void openProductByName(String name) {
        productCard(name).findElement(PRODUCT_NAME).click();
    }

    public void openProductByImage(String name) {
        productCard(name).findElement(PRODUCT_IMAGE).click();
    }

    public String detailsName() {
        return driver.findElement(By.cssSelector(".product-name h1")).getText().trim();
    }

    public String listPrice(String name) {
        return priceFrom(productCard(name));
    }

    public String detailsPrice() {
        return driver.findElement(By.cssSelector(".product-price span")).getText().trim();
    }

    public boolean isDiscounted(String name) {
        return !productCard(name).findElements(OLD_PRICE).isEmpty();
    }

    public List<BigDecimal> productPrices() {
        return driver.findElements(PRODUCT_CARDS).stream()
                .map(card -> money(priceFrom(card)))
                .collect(Collectors.toList());
    }

    public Map<String, Integer> productNameCounts() {
        Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
        for (String name : productNames()) {
            Integer count = counts.get(name);
            counts.put(name, count == null ? 1 : count + 1);
        }
        return counts;
    }

    public void sortLowToHigh() {
        new Select(driver.findElement(SORT_DROPDOWN)).selectByVisibleText("Price: Low to High");
    }

    public void sortHighToLow() {
        new Select(driver.findElement(SORT_DROPDOWN)).selectByVisibleText("Price: High to Low");
    }

    public void sortByPrice(String direction) {
        if ("low to high".equalsIgnoreCase(direction)) {
            sortLowToHigh();
        } else if ("high to low".equalsIgnoreCase(direction)) {
            sortHighToLow();
        } else {
            throw new IllegalArgumentException("Unknown price sort direction: " + direction);
        }
    }

    public int countProductsWithSamePrice() {
        Map<BigDecimal, Integer> counts = new LinkedHashMap<BigDecimal, Integer>();
        for (BigDecimal price : productPrices()) {
            BigDecimal key = price.stripTrailingZeros();
            Integer count = counts.get(key);
            counts.put(key, count == null ? 1 : count + 1);
        }
        int max = 0;
        for (Integer count : counts.values()) {
            max = Math.max(max, count);
        }
        return max;
    }

    public boolean hasDiscountsFor(String... names) {
        for (String name : names) {
            if (!isDiscounted(name)) {
                return false;
            }
        }
        return true;
    }

    public boolean pricesAreSorted(boolean ascending) {
        List<BigDecimal> prices = new ArrayList<BigDecimal>(productPrices());
        for (int i = 1; i < prices.size(); i++) {
            int order = prices.get(i - 1).compareTo(prices.get(i));
            if (ascending ? order > 0 : order < 0) {
                return false;
            }
        }
        return !prices.isEmpty();
    }

    public List<String> productNames() {
        return driver.findElements(PRODUCT_CARDS).stream()
                .map(card -> card.findElement(PRODUCT_NAME).getText().trim())
                .collect(Collectors.toList());
    }

    private WebElement productCard(String name) {
        return driver.findElements(PRODUCT_CARDS).stream()
                .filter(card -> card.findElement(PRODUCT_NAME).getText().trim().equals(name))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Product was not found: " + name));
    }

    private String priceFrom(WebElement card) {
        return card.findElement(PRODUCT_PRICE).getText().trim();
    }

    private BigDecimal money(String text) {
        return new BigDecimal(text.replaceAll("[^0-9.,]", "").replace(',', '.'));
    }
}
