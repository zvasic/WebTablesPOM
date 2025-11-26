package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ElementsPage {

    WebDriver driver;
    WebElement webTablesButton;

    public ElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getWebTablesButton() {
        WebElement elements = null;
        List<WebElement> listaElemenata = driver.findElements(By.className("text"));
        for(int i = 0; i< listaElemenata.size();i++){
            if(listaElemenata.get(i).getText().equals("Web Tables")){
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", listaElemenata.get(i));
                elements = listaElemenata.get(i);
                break;
            }
        }
        return elements;
    }

    // -------------------------

    public void clickOnWebTablesButton(){
        getWebTablesButton().click();
    }
}
