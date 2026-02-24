package myTestCases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

//import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class DataBaseTest {

	Connection con;
	Statement stmt;
	ResultSet rs;
	
	WebDriver driver = new ChromeDriver();
	
	Random rand = new Random();
	
	String firstname;
	String lastname;
	String customerID;
	String customerphone;
	
	int randNum1 = rand.nextInt(5984);
	int randNum2 = rand.nextInt(198);
	String Website = "https://automationteststore.com/";

	@BeforeTest
	public void MyBeforeTest() throws SQLException {
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels", "root", "sewar");
		driver.get(Website);
		driver.manage().window().maximize();
	}

	@Test(priority = 1, enabled =false)
	public void MyTestToAddData() throws SQLException {

		stmt = con.createStatement();
		String Query = "INSERT INTO customers (customerNumber, customerName, contactLastName, contactFirstName, phone, addressLine1, addressLine2, city, state, postalCode, country, salesRepEmployeeNumber, creditLimit) VALUES (255, 'Sewar Almomani Store', 'Almomani', 'Sewar', '+962790123456', 'Queen Rania Street', 'Building 12', 'Amman', 'Amman', '11181', 'Jordan', 1370, 85000.00);";
		stmt.executeUpdate(Query);
	}

	@Test(priority = 2 ,enabled=true)
	public void ReadData() throws SQLException {
		stmt = con.createStatement();
		String Query = "select *  from customers where customerNumber=255";
		rs = stmt.executeQuery(Query);
		while (rs.next()) {
			firstname = rs.getString("customerName");
			lastname = rs.getString("contactLastName");
			customerID = rs.getString("customerNumber");
			customerphone = rs.getString("phone");
			System.out.println(firstname);

		}

	}

	@Test(priority = 3,enabled=true)
	public void SignupWithDataBase() throws InterruptedException {
		String TheEmail = firstname + lastname + randNum1 + randNum2 + "@gmail.com";

		WebElement LoginAndSignup = driver.findElement(By.linkText("Login or register"));
		LoginAndSignup.click();
		// To press Continue Button
		WebElement ContinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));
		ContinueButton.click();
		// Inside Signup

		// Elements

		WebElement FirstNameButton = driver.findElement(By.id("AccountFrm_firstname"));
		WebElement LastNameButton = driver.findElement(By.id("AccountFrm_lastname"));
		WebElement EmailInput = driver.findElement(By.id("AccountFrm_email"));
		WebElement AddressInput = driver.findElement(By.id("AccountFrm_address_1"));
		WebElement CountryDropDown = driver.findElement(By.id("AccountFrm_country_id"));
		WebElement StateDropDown = driver.findElement(By.id("AccountFrm_zone_id"));
		WebElement CityInput = driver.findElement(By.id("AccountFrm_city"));
		WebElement PostCodeInput = driver.findElement(By.id("AccountFrm_postcode"));
		WebElement LoginNameInput = driver.findElement(By.id("AccountFrm_loginname"));
		WebElement PasswordInput = driver.findElement(By.id("AccountFrm_password"));
		WebElement ConfirmPassInput = driver.findElement(By.id("AccountFrm_confirm"));
		WebElement AgreeInput = driver.findElement(By.id("AccountFrm_agree"));
		WebElement Continue2Input = driver.findElement(By.cssSelector(".btn.btn-orange.pull-right.lock-on-click"));

		// Action
		FirstNameButton.sendKeys(firstname);
		LastNameButton.sendKeys(lastname);
		EmailInput.sendKeys(TheEmail);
		AddressInput.sendKeys("Ajloun");
		Select selectCountry = new Select(CountryDropDown);
		// selectCountry.selectByVisibleText("Iraq");
		int Rand1 = rand.nextInt(CountryDropDown.findElements(By.tagName("option")).size());
		// selectCountry.selectByIndex(Rand1);
		selectCountry.selectByValue("108");
		Thread.sleep(3000);
		Select selectState = new Select(StateDropDown);
		int Rand2 = rand.nextInt(StateDropDown.findElements(By.tagName("option")).size());
		selectState.selectByIndex(Rand2);
		CityInput.sendKeys("RandomCity");
		PostCodeInput.sendKeys(customerID);
		// Assertion

		// Assert.assertEquals(driver.getCurrentUrl().contains("success"), true);

	}

	@Test(priority = 4, enabled = false)
	public void MyTestToUpdateData() throws SQLException {

		stmt = con.createStatement();
		String Query = "UPDATE customers SET customerName='Ayat Almomani' where  customerNumber = 255";
		stmt.executeUpdate(Query);
	}

	@Test(priority = 5, enabled = false)
	public void MyTestToUDeleteData() throws SQLException {

		stmt = con.createStatement();
		String Query = "delete from customers where customerNumber=255";
		stmt.executeUpdate(Query);
	}

}