package com.yatra.automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraAutomationScript {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--disable-notifications");
		
		//Launch browser
		WebDriver wd=new ChromeDriver(chromeOptions);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(10)); // wait until a maximum of 10 seconds
		
		wd.get("https://www.yatra.com/"); // load the website
		wd.manage().window().maximize();
		
		//check pop-up
		By popUpLocator = By.xpath("//div[contains(@class, 'style_popup')][1]");
		WebElement popUpElement = wait.until(ExpectedConditions.visibilityOfElementLocated(popUpLocator));
		WebElement crossButton = popUpElement.findElement(By.xpath(".//img[@alt = 'cross']"));
		crossButton.click();
	
		
		By departureDateButttonLocator = By.xpath("//div[@aria-label='Departure Date inputbox' and @role='button']");
		

		// WebElement departureDateButton = wd.findElement(departureDateButttonLocator);
		WebElement departureDateButton = wait.until(ExpectedConditions.elementToBeClickable(departureDateButttonLocator));
		
		departureDateButton.click();

        //List <WebElement> calendarMonthsWebElement = wd.findElements(calendarMonthLocator);
        
		WebElement currentMonthWebElement = selectMonth(wait, 0);
		WebElement nextMonthWebElement = selectMonth(wait, 1);
        Thread.sleep(2000);
        
        String lowestCurrentMonth = getMeLowestPrice(currentMonthWebElement);
        String lowestNextMonth = getMeLowestPrice(nextMonthWebElement);
        
        System.out.println(lowestCurrentMonth);
        System.out.println(lowestNextMonth);
        comparePrices(lowestCurrentMonth, lowestNextMonth);
        

	}

	public static String getMeLowestPrice(WebElement monthWebElement) {
		By priceLocator = By.xpath(".//span[contains(@class, 'custom-day-content ')]");
        List <WebElement> decPriceList = monthWebElement.findElements(priceLocator);
        
        
        int lowestPrice = Integer.MAX_VALUE;
        WebElement priceElement = null;
        for(WebElement price : decPriceList)
        {
        	//get all the prices
        	String priceString = price.getText();
        	
        	if(priceString.length()>0) {
        	priceString = priceString.replace("₹", "").replace(",", "");
        	System.out.println(priceString);
        	
        	// smallest number
        	// convert string values to integers
        	int priceInt = Integer.parseInt(priceString);
        	if (priceInt < lowestPrice)
        	{
        		lowestPrice = priceInt;
        		priceElement = price;
        	}
        	
        }
        }
        
       WebElement dateElement = priceElement.findElement(By.xpath(".//../.."));
        
        String result = dateElement.getAttribute("aria-label")+"  Price is Rs"+lowestPrice;
        return result;
	}
	
	public static WebElement selectMonth(WebDriverWait wait, int index) {
		
		By calendarMonthLocator = By.xpath("//div[@class='react-datepicker__month-container']");
        List <WebElement> calendarMonthsList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(calendarMonthLocator));
        System.out.println(calendarMonthsList.size());
        
        WebElement monthCalendarWebElement = calendarMonthsList.get(index);// current month
        return monthCalendarWebElement;
	}
	
	public static void comparePrices(String currentMonthPrice, String nextMonthPrice)
	{
		int currentMonthRsIndex = currentMonthPrice.indexOf("Rs");
		int nextMonthRsIndex = nextMonthPrice.indexOf("Rs");
		
		String currentPrice = currentMonthPrice.substring(currentMonthRsIndex+2);
		String nextPrice = nextMonthPrice.substring(currentMonthRsIndex+2);
		
		int current = Integer.parseInt(currentPrice);
		int next = Integer.parseInt(nextPrice);
		
		if(current < next)
		{
			System.out.println("Lowest price of 2 months:"+current);
		}
		
		else
		{
			System.out.println("Lowest price of 2 months:"+next);
		}
	}

}
