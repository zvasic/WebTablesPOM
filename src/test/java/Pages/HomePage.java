package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage {
    WebDriver driver;
    WebElement elementsButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getElementsButton() {
        WebElement elements = null;
        List<WebElement> listaElemenata = driver.findElements(By.className("card-body"));
        for(int i = 0; i< listaElemenata.size();i++){
            if(listaElemenata.get(i).getText().equals("Elements")){
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", listaElemenata.get(i));
                elements = listaElemenata.get(i);
                break;
            }
        }
        return elements;
    }

    // ---------------------

    public void clickOnElementsButton(){
        getElementsButton().click();
    }
}
