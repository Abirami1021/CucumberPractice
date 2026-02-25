package stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;
import java.util.Map;

public class Logindatatble {

    WebDriver driver;

    @Given("I open the browser")
    public void i_open_the_browser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("I open the login page using datatables")
    public void i_open_the_login_page() {
        driver.get("https://www.saucedemo.com/");
    }

    @When("I enter username and password using datatable")
    public void i_enter_username_and_password_using_datatable(DataTable dataTable) {

        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        String username = data.get(0).get("username");
        String password = data.get(0).get("password");

        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("I click on login button and enter")
    public void i_click_on_login_button() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("I should see the home page and further details")
    public void i_should_see_the_home_page() {
        System.out.println("Login Successful");
        driver.quit();
    }
}