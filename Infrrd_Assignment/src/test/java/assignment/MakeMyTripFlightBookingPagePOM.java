package assignment;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MakeMyTripFlightBookingPagePOM {
	@FindBy(xpath="//img[@alt='minimize']")
	private WebElement firstPopup;
	@FindBy(xpath ="//span[@class='commonModal__close']")
	private WebElement secondPopUp;
	@FindBy(xpath = "//li[@class='menu_Flights']")
	private WebElement flightOption;
	@FindBy(id="fromCity")
	private WebElement city;
	@FindBy(xpath = "//input[@placeholder='From']")
	private WebElement fromLocation;
	@FindBy(id="toCity")
	private WebElement toCity;
	@FindBy(xpath = "//input[@placeholder='To']")
	private WebElement dropLocation;
	@FindBy(xpath = "(//div[@class='datePickerContainer']//div[@class='DayPicker-Body'])[2]//div[@aria-label='Mon Jan 05 2026']")
	private WebElement departureDate;
	@FindBy(xpath = "//a[@class='primaryBtn font24 latoBold widgetSearchBtn '] ")
	private WebElement searchButton;
	
	
	
	
	
	public MakeMyTripFlightBookingPagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public void clickFirstPopUP() {
		firstPopup.click();
	}
	public void clickSecondPopUP() {
		secondPopUp.click();
	}
	public void clickFlightOption() {
		flightOption.click();
	}
	public void clickFromCity() {
		city.click();
	}	
	public void enterFromLocation(String from_location) throws AWTException, InterruptedException {
		fromLocation.sendKeys(from_location);
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}
	public void clicktoCity(WebDriver driver) {
		Actions a=new Actions(driver);
		WebElement toCity = driver.findElement(By.id("toCity"));
		a.moveToElement(toCity).perform();
		a.click().perform();
		a.click().perform();
	}
	public void enterDropLocation(String drop_location) throws AWTException, InterruptedException {
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	
	}
	
	public void clickonDeparturedate() {
		departureDate.click();
	}

	public void clickonSearchButton() {
		searchButton.click();
	}
}

