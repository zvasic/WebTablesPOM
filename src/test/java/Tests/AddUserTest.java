package Tests;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddUserTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){
        driver.navigate().to("https://demoqa.com/");
        homePage.clickOnElementsButton();
        elementsPage.clickOnWebTablesButton();
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/webtables");
    }

    @Test(priority = 10)
    public void testAddSingleUser(){
        String userFirstName = "Zoran";
        String userLastName = "Vasic";
        String userEmail = "email@example.com";
        String userAge = "50";
        String userSalary = "50";
        String userDepartment = "QA";

        wait.until(
                ExpectedConditions.elementToBeClickable(webTablesPage.getAddUserButton())
        );
        Assert.assertTrue(webTablesPage.getAddUserButton().isDisplayed());
        webTablesPage.clickOnAddUserButton();

        // WAIT FOR MODAL (DO NOT USE OLD ELEMENTS)
        WebElement modalWindow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal.show")));
        WebElement userForm = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userForm")));

        Assert.assertTrue(userForm.isDisplayed());
        Assert.assertTrue(userForm.isDisplayed());

        webTablesPage.inputFirstName(userFirstName);
        webTablesPage.inputLastName(userLastName);
        webTablesPage.inputUserEmail(userEmail);
        webTablesPage.inputAge(userAge);
        webTablesPage.inputSalary(userSalary);
        webTablesPage.inputDepertment(userDepartment);
        webTablesPage.clickOnSubmitButton();

        webTablesPage.chechIfUserAdded(userEmail);

        Assert.assertTrue(webTablesPage.getAddUserButton().isDisplayed());
    }

    @Test(priority = 20)
    public void testAddMultipleUsers(){
        String userFirstName = "Zoran";
        String userLastName = "Vasic";
        String userEmail1 = "email";
        String userEmail2 = "@example.com";
        String userAge = "50";
        String userSalary = "50";
        String userDepartment = "QA";

        for (int i = 1; i < 4; i++) {
            wait.until(
                    ExpectedConditions.elementToBeClickable(webTablesPage.getAddUserButton())
            );
            webTablesPage.clickOnAddUserButton();

            Assert.assertTrue(webTablesPage.getAddUserButton().isDisplayed());

            // WAIT FOR MODAL (DO NOT USE OLD ELEMENTS)
            WebElement modalWindow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal.show")));
            WebElement userForm = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userForm")));

            Assert.assertTrue(userForm.isDisplayed());
            Assert.assertTrue(userForm.isDisplayed());

            webTablesPage.inputFirstName(userFirstName+i);
            webTablesPage.inputLastName(userLastName+i);
            webTablesPage.inputUserEmail(userEmail1+i+userEmail2);
            webTablesPage.inputAge(userAge);
            webTablesPage.inputSalary(userSalary);
            webTablesPage.inputDepertment(userDepartment);
            webTablesPage.clickOnSubmitButton();

            webTablesPage.chechIfUserAdded(userEmail1+i+userEmail2);

            Assert.assertTrue(webTablesPage.getAddUserButton().isDisplayed());
        }
    }
}