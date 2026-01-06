package automationStore;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class myNewTestCases extends myData {
	String TheWebsite = "https://automationteststore.com/";
	String signUpPage = "https://automationteststore.com/index.php?rt=account/create";
	String theLoginPage = "https://automationteststore.com/index.php?rt=account/login";
	WebDriver driver = new ChromeDriver();
	String address = "Amman - SportCity";
	String homePage = "https://automationteststore.com/";
	String theAccessoriesPage = "https://automationteststore.com/index.php?rt=product/category&path=68";
	// WebElement addToCartButton;
	String lastAddedProductId = "";

	@Test(priority = 1)
	public void mySetUp() {
		driver.get(TheWebsite);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}

	@Test(priority = 2)
	public void signUpPage() throws InterruptedException {

		driver.get(signUpPage);

		WebElement firstNameInput = driver.findElement(By.id("AccountFrm_firstname"));
		WebElement lastNameInput = driver.findElement(By.id("AccountFrm_lastname"));
		WebElement emailInput = driver.findElement(By.id("AccountFrm_email"));

		firstNameInput.sendKeys(firstName[randomFirstName]);
		lastNameInput.sendKeys(lastName[randomLastName]);
		emailInput.sendKeys(theEmail);

		WebElement addressInput = driver.findElement(By.id("AccountFrm_address_1"));
		addressInput.sendKeys(address);

		WebElement countryInput = driver.findElement(By.id("AccountFrm_country_id"));
		Select selectCountry = new Select(countryInput);
		int randomCountrySelect = rand.nextInt(selectCountry.getOptions().size());
		selectCountry.selectByIndex(randomCountrySelect);

		Thread.sleep(3000);

		WebElement regionInput = driver.findElement(By.id("AccountFrm_zone_id"));
		Select selectRegion = new Select(regionInput);
		int randomRegionSelect = rand.nextInt(selectRegion.getOptions().size() - 1) + 1;
		selectRegion.selectByIndex(randomRegionSelect);

		List<WebElement> city1 = regionInput.findElements(By.tagName("option"));
		String theCity = city1.get(randomRegionSelect).getText();

		WebElement cityInput = driver.findElement(By.id("AccountFrm_city"));
		cityInput.sendKeys(theCity);

		WebElement zipCodeInput = driver.findElement(By.id("AccountFrm_postcode"));
		zipCodeInput.sendKeys("19959");

		WebElement loginNameInput = driver.findElement(By.id("AccountFrm_loginname"));
		loginNameInput.sendKeys(theLoginName);

		WebElement passInput = driver.findElement(By.id("AccountFrm_password"));
		passInput.sendKeys(thePass);

		WebElement passInput2 = driver.findElement(By.id("AccountFrm_confirm"));
		passInput2.sendKeys(thePass);

		WebElement policy = driver.findElement(By.id("AccountFrm_agree"));
		policy.click();

		WebElement continueBtn = driver.findElement(By.className("btn-orange"));
		continueBtn.click();

		Boolean actualResult = driver.getPageSource().contains(actualMessage);
		boolean expectedValue = true;
		Assert.assertEquals(actualResult, expectedValue);

		WebElement continueButton = driver.findElement(By.cssSelector(".btn.btn-default.mr10"));
		continueButton.click();
	}
	
	@Test(priority = 3)
	public void logOut() {
		driver.findElement(By.linkText("Logoff")).click();
		// WebElement continBtn2 =
		// driver.findElement(By.xpath("//a[normalize-space()='Continue']"));
		// continBtn2.click();
	}

	@Test(priority = 4)
	public void logIn() throws InterruptedException {

		driver.get(theLoginPage);

		WebElement loginUserName = driver.findElement(By.id("loginFrm_loginname"));
		loginUserName.sendKeys(theLoginName);

		WebElement loginPassword = driver.findElement(By.id("loginFrm_password"));
		loginPassword.sendKeys(thePass);

		WebElement loginBtn = driver.findElement(By.xpath("//button[@title='Login']"));
		loginBtn.click();

		Thread.sleep(2000);
		boolean actualLoginMessage = driver.getPageSource().contains(LoginMessage);
		boolean expectedLoginMessage = true;
		Assert.assertEquals(actualLoginMessage, expectedLoginMessage);
	}

	@Test(priority = 5)
	public void addToCart() throws InterruptedException {

		driver.get(homePage);
		driver.get(theAccessoriesPage);

		while (true) {

			List<WebElement> itemNames = driver.findElements(By.cssSelector("a.prdocutname"));

			int randomProduct = rand.nextInt(itemNames.size());
			WebElement chosenProduct = itemNames.get(randomProduct);

			if (!chosenProduct.isDisplayed()) {
				continue;
			}

			chosenProduct.click();
			Thread.sleep(2000);

			// ADDED: get product id
			String productId = driver.getCurrentUrl().split("product_id=")[1];

			// ADDED: skip if same as last added
			if (productId.equals(lastAddedProductId)) {
				driver.navigate().back();
				continue;
			}

			if (driver.getCurrentUrl().contains("product_id=116")) {

				List<WebElement> allRadioButtons = driver.findElements(By.name("option[344][]"));
				int randomRadioBtn = rand.nextInt(allRadioButtons.size());
				allRadioButtons.get(randomRadioBtn).click();
			}

			List<WebElement> addToCartBtn = driver.findElements(By.cssSelector(".cart"));

			if (!addToCartBtn.isEmpty() && addToCartBtn.get(0).isDisplayed() && addToCartBtn.get(0).isEnabled()) {
				addToCartBtn.get(0).click();
				lastAddedProductId = productId; // After clicking add
				break;
			}

			driver.navigate().back();
		}
	}

	@Test(priority = 6)
	public void checkOut() throws InterruptedException {
		WebElement checkOutButton = driver.findElement(By.id("cart_checkout1"));
		checkOutButton.click();

		WebElement confirmOrderButton = driver.findElement(By.id("checkout_btn"));
		confirmOrderButton.click();
		Thread.sleep(2000);
		WebElement continBtn = driver.findElement(By.cssSelector("a[title='Continue']"));
		Thread.sleep(2000);
		continBtn.click();
	}


}
