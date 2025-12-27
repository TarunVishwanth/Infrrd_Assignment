package assignment;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MakeMyTripTrainBookingPagePOM {
	@FindBy(xpath = "//li[@class='menu_Trains']")
	private WebElement train;

	@FindBy(xpath = "//div[@class='rsw_inputBox selectRailCity']")
	private WebElement fromCity;

	@FindBy(xpath = "//input[@placeholder='From']")
	private WebElement enterFromCity;

	@FindBy(xpath = "//input[@placeholder='To']")
	private WebElement enterToCity;
	@FindBy(xpath="//div[@aria-label='Mon Jan 05 2026']")
	private WebElement date;
	@FindBy(xpath = "//li[@data-cy='SL']")
	private WebElement sleeperClass;
	@FindBy(xpath = "//a[@class='primaryBtn font24 latoBold widgetSearchBtn borderRadius32']")
	private WebElement searchButton;
	@FindBy(xpath="//div[@class='ListingCard_listingSectionList__lgFWg']//p[@data-testid='train-name']")
	private List<WebElement> trainName;
	@FindBy(xpath = "//div[@class='ListingCard_listingSectionList__lgFWg']//span[@class='ListingCard_timeText__VVsOS ListingCard_latoBlack__g7ftF']")
	private List<WebElement> trainTime;

	public MakeMyTripTrainBookingPagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void clickOnTrains() {
		train.click();
	}
	public void clickOnFromCity() {
		fromCity.click();
	}
	public void enterFromCityName(String city) throws InterruptedException, AWTException {
		enterFromCity.sendKeys(city);
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);

	}
	public void enterToCityName(String city) throws InterruptedException, AWTException {
		enterToCity.sendKeys(city);
		Thread.sleep(2000);
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);

	}
	public void clickOnDate() throws AWTException {
		date.click();
	}
	public void clickOnSleeperClass() throws AWTException {
		sleeperClass.click();
	}
	public void clickOnSearchButton()throws AWTException {
		searchButton.click();

	}
	public void getTrainName() {
		for(int i=0;i<trainName.size();i++) {
			WebElement trainNames = trainName.get(i);
			System.out.println(trainNames.getText());
		}
	}
	public void getTrainTime() {
		for(int i=0;i<trainTime.size();i++) {
			WebElement trainTimes = trainTime.get(i);
			System.out.println(trainTimes.getText());
		}
		
	}
	public void getTrainDetails() {
		for(int i=0;i<trainName.size();i++) {
		WebElement trainNames = trainName.get(i);
		WebElement trainTimes = trainTime.get(i);
		System.out.println(trainNames.getText()+":"+trainTimes.getText());
	}
		
	}
	
}