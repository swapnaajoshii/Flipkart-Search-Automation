package demo.wrappers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {
    public static void enterText(WebElement element, String text) {
        try {
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void searchProduct(ChromeDriver driver, String productName) {
        try {
            WebElement searchBox = driver.findElement(By.name("q"));
            enterText(searchBox, productName);
            searchBox.submit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void sortByPopularity(ChromeDriver driver) {
        try {
            WebElement sortDropdown = driver.findElement(By.xpath("//div[text()='Popularity']"));
            sortDropdown.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void checkBox(ChromeDriver driver, String checkboxText) {
        try {
            WebElement element = driver.findElement(By.xpath("//div[@class='buvtMR' and text()='" 
                + checkboxText + "']/preceding-sibling::div[@class='ybaCDx']"));
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void countItemsWithRatingLessThanOrEqual(ChromeDriver driver, double rating) {
        int count = 0;
        try {
            List<WebElement> ratingElements = driver.findElements(By.xpath("//div[@class='col col-7-12']//div[@class='a7saXW']//span[@class='CjyrHS']"));
            for (int i = 0; i < ratingElements.size(); i++) {
                try {
                    String ratingText = ratingElements.get(i).getText().trim();
                    if (Double.parseDouble(ratingText) <= rating) {
                        count++;
                    }
                } catch (Exception ex) {
                    System.out.println("Skipping element at index " + i + ": " + ex.getMessage());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Count of items with rating <= " + rating + ": " + count);
    }

    public static void printItemsWithDiscount(ChromeDriver driver, int minDiscount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='jIjQ8S']")));
        
        List<WebElement> listElements = driver.findElements(By.xpath("//div[@class='jIjQ8S']"));
        System.out.println("Total products found: " + listElements.size());
        
        String[][] discountedProductData = new String[listElements.size()][2];
        int count = 0;
        
        for (int i = 0; i < listElements.size(); i++) {
            try{
                WebElement discountElement = listElements.get(i).findElement(By.xpath(".//div[@class='HQe8jr']"));
                WebElement titleElement = listElements.get(i).findElement(By.xpath(".//div[@class='RG5Slk']"));
                
                String title = titleElement.getText().trim();
                String discount = discountElement.getText().trim().replace("% off", "").replace("%", "").trim();
                
                discountedProductData[count][0] = title;
                discountedProductData[count][1] = discount;
                count++;
            }catch(Exception e){
                System.out.println("Skipping product " + i + ": " + e.getMessage());
            }
        }

        if(count == 0) {
            System.out.println("No products with discount found.");
            System.out.println("Products with discount more than " + minDiscount + "% : 0");
            return;
        }

        int filteredCount = 0;
        System.out.println("Products with discount more than " + minDiscount + "% : " + filteredCount);

        for(int i=0; i<count; i++){
            if(Integer.parseInt(discountedProductData[i][1]) > minDiscount){
                System.out.println("Title: " + discountedProductData[i][0] + ", Discount: " + discountedProductData[i][1] + "%");
                filteredCount++;
            }
        }
    }

    public static void filterByRatingAndPrintTopReviewed(ChromeDriver driver, double minRating, int topN) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='RGLWAk']")));
            
            checkBox(driver, "4★ & above");
            Thread.sleep(3000);
            
            List<WebElement> products = driver.findElements(By.xpath("//div[@class='RGLWAk']"));
            String[][] productData = new String[products.size()][3];
            int validCount = 0;
            
            for (int i = 0; i < products.size(); i++) {
                try {
                    WebElement titleElement = products.get(i).findElement(By.xpath(".//a[@class='pIpigb']"));
                    WebElement imageElement = products.get(i).findElement(By.xpath(".//img[@class='UCc1lI']"));
                    WebElement reviewElement = products.get(i).findElement(By.xpath(".//span[@class='Wphh3N']"));
                    
                    String title = titleElement.getText();
                    String imageUrl = imageElement.getAttribute("src");
                    String reviewText = reviewElement.getText().replace(",", "").replace("(", "").replace(")", "").trim();
                    
                    if (!reviewText.isEmpty() && Integer.parseInt(reviewText) > 0) {
                        productData[validCount][0] = title;
                        productData[validCount][1] = imageUrl;
                        productData[validCount][2] = reviewText;
                        validCount++;
                    }
                } catch (Exception e) {}
            }
            
            for (int i = 0; i < validCount - 1; i++) {
                for (int j = 0; j < validCount - i - 1; j++) {
                    if (Integer.parseInt(productData[j][2]) < Integer.parseInt(productData[j + 1][2])) {
                        String[] temp = productData[j];
                        productData[j] = productData[j + 1];
                        productData[j + 1] = temp;
                    }
                }
            }
            
            for (int i = 0; i < topN && i < validCount; i++) {
                System.out.println("Title: " + productData[i][0] + ", Image URL: " + productData[i][1]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


