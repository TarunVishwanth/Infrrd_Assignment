package assignment;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class MakeMyTripTest {
	WebDriver driver;
	@BeforeTest
	public void openBrowser() {
		driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
	}
	@Test(priority = 1)
	public void runFlightBooking() throws AWTException, InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		MakeMyTripFlightBookingPagePOM bookFLight=new MakeMyTripFlightBookingPagePOM(driver);
		bookFLight.clickFirstPopUP();
		bookFLight.clickSecondPopUP();
		bookFLight.clickFlightOption();
		bookFLight.clickFromCity();
		bookFLight.enterFromLocation("Bengaluru");
		bookFLight.clickFirstPopUP();
		bookFLight.clicktoCity(driver);
		bookFLight.enterDropLocation("Mumbai");
		bookFLight.clickonDeparturedate();
		bookFLight.clickonSearchButton();
	}

	@Test(priority = 2)
	public void runTrainBooking() throws InterruptedException, AWTException {
		driver.switchTo().newWindow(WindowType.TAB);
			driver.navigate().to("https://www.makemytrip.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			MakeMyTripFlightBookingPagePOM bookFlight=new MakeMyTripFlightBookingPagePOM(driver);
			driver.get("https://www.makemytrip.com/");
			bookFlight.clickFirstPopUP();
			bookFlight.clickSecondPopUP();
			MakeMyTripTrainBookingPagePOM bookTrain=new MakeMyTripTrainBookingPagePOM(driver);
			bookTrain.clickOnTrains();
			bookTrain.clickOnFromCity();
			bookTrain.enterFromCityName("Bangalore");
			bookTrain.enterToCityName("Mysore");
			bookTrain.clickOnDate();
			bookTrain.clickOnSleeperClass();
			bookTrain.clickOnSearchButton();
			bookTrain.getTrainDetails();
	}
	@AfterTest
	public void closeWindow() {
		driver.quit();
	}
}