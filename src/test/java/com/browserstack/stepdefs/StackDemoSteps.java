package com.browserstack.stepdefs;

import com.browserstack.pageobjects.HomePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StackDemoSteps {
    private WebDriver driver, additionalDriver;
    private HomePage homePage;
    private WebDriverWait wait;


    @Before
    public void setUp() throws MalformedURLException {
//        MutableCapabilities capabilities = new MutableCapabilities();
//        HashMap<String, String> bstackOptions = new HashMap<>();
//        bstackOptions.putIfAbsent("source", "cucumber-java:sample-master:v1.2");
//        capabilities.setCapability("bstack:options", bstackOptions);

        MutableCapabilities capabilities = new MutableCapabilities();
//        HashMap<String, Object> bstackOptions = new HashMap<String, Object>();
//        capabilities.setCapability("browserName", "Chrome");
//        bstackOptions.put("os", "Windows");
//        bstackOptions.put("osVersion", "10");
//        bstackOptions.put("browserVersion", "120.0");
//        bstackOptions.put("userName", System.getenv("BROWSERSTACK_USERNAME"));
//        bstackOptions.put("accessKey", System.getenv("BROWSERSTACK_ACCESS_KEY"));
//        bstackOptions.put("consoleLogs", "info");
//        capabilities.setCapability("bstack:options", bstackOptions);



        System.out.println(System.getenv("BROWSERSTACK_USERNAME"));


        driver = new RemoteWebDriver(
                new URL("https://hub-cloud.browserstack.com/wd/hub"), capabilities);

        //driver = new ChromeDriver();

        additionalDriver =  new RemoteWebDriver(
                new URL("https://hub.browserstack.com/wd/hub"), capabilities);

        wait = new WebDriverWait(additionalDriver, Duration.ofSeconds(30));

        homePage = new HomePage(driver);
    }

    @Given("^I am on the website '(.+)'$")
    public void I_am_on_the_website(String url) throws Throwable {
        System.out.println("url => "+url);
        driver.get(url);
        Thread.sleep(2000);
    }

    @When("^I select a product and click on 'Add to cart' button")
    public void I_select_a_product_and_add_to_cart() throws Throwable {
        homePage.selectFirstProductName();
        homePage.clickAddToCartButton();
        Thread.sleep(2000);
    }

    @Then("the product should be added to cart")
    public void product_should_be_added_to_cart() {
        homePage.waitForCartToOpen();
        Assert.assertEquals(homePage.getSelectedProductName(), homePage.getProductCartText());
    }

    @Then("the page title should contain '(.+)'$")
    public void page_title_should_contain(String expectedTitle) {
        Assert.assertTrue(driver.getTitle().contains(expectedTitle));
    }

    @Given("I am on the medistack '(.+)'$")
    public void I_am_on_the_medistack(String url) throws Throwable {
        additionalDriver.get(url);
        Thread.sleep(2000);
    }

    @When("I search for Doctors")
    public void I_search_for_Doctors()
    {
        /*WebElement findDoctors= additionalDriver.findElement(By.xpath("(//button[text()=\"Find Doctors\"])[1]"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[text()=\"Find Doctors\"])[1]")));*/
        WebElement findDoctors= additionalDriver.findElement(By.id("doctor-search"));
        findDoctors.sendKeys("Cardiologist");
        WebElement searchBtn= additionalDriver.findElement(By.xpath("//button[@type=\"submit\"]"));
        searchBtn.click();
    }

    @Then("doctors should be found")
    public void doctors_should_be_found()
    {
        WebElement doctors = additionalDriver.findElement(By.xpath("//p[text()=\"2 doctors found\"]"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()=\"2 doctors found\"]")));
        Assert.assertTrue(doctors.getText().contains("2"));
    }



    @After
    public void teardown(Scenario scenario) throws Exception {
        Thread.sleep(2000);
        driver.quit();
        additionalDriver.quit();
    }
}
