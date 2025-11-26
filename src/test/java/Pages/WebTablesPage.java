package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class WebTablesPage {
    WebDriver driver;
    WebElement addUserButton;

    WebElement firstName;
    WebElement lastName;
    WebElement userEmail;
    WebElement age;
    WebElement salary;
    WebElement department;
    WebElement submitButton;

    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getAddUserButton() {
        return driver.findElement(By.id("addNewRecordButton"));
    }

    public WebElement getFirstName() {
        return driver.findElement(By.id("firstName"));
    }

    public WebElement getLastName() {
        return driver.findElement(By.id("lastName"));
    }

    public WebElement getUserEmail() {
        return driver.findElement(By.id("userEmail"));
    }

    public WebElement getAge() {
        return driver.findElement(By.id("age"));
    }

    public WebElement getSalary() {
        return driver.findElement(By.id("salary"));
    }

    public WebElement getDepartment() {
        return driver.findElement(By.id("department"));
    }

    public WebElement getSubmitButton() {
        return driver.findElement(By.id("submit"));
    }
// --------------------

    public void clickOnAddUserButton() {
        getAddUserButton().click();
    }

    public void inputFirstName(String userFirstName) {
        getFirstName().clear();
        getFirstName().sendKeys(userFirstName);
    }

    public void inputLastName(String userLastName) {
        getLastName().clear();
        getLastName().sendKeys(userLastName);
    }

    public void inputUserEmail(String userEmail) {
        getUserEmail().clear();
        getUserEmail().sendKeys(userEmail);
    }

    public void inputAge(String userAge) {
        getAge().clear();
        getAge().sendKeys(userAge);
    }

    public void inputSalary(String userSalary) {
        getSalary().clear();
        getSalary().sendKeys(userSalary);
    }

    public void inputDepertment(String userDepartment) {
        getDepartment().clear();
        getDepartment().sendKeys(userDepartment);
    }

    public void clickOnSubmitButton() {
        getSubmitButton().click();
    }

    // pod pretpostavkom da je Email jedinstven
    public void chechIfUserAdded (String userEmailValue){
        List<WebElement> listaElemenataTabele = driver.findElements(By.className("rt-td"));
        boolean isPresent = false;
        for (int k = 0; k < listaElemenataTabele.size(); k++) {
            if (listaElemenataTabele.get(k).getText().equals(userEmailValue)) {
                isPresent = true;
                break;
            }
        }
        Assert.assertTrue(isPresent);
    }
}
