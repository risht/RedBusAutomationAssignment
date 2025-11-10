package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignmentFinalSolution {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		
		WebDriver wd = new ChromeDriver(options);
		WebDriverWait wait = new WebDriverWait(wd,Duration.ofSeconds(30));
		
		
		wd.get("https://www.redbus.in/");
		
		
		By sourceButtonLocator=By.xpath("//div[contains(@class,\"inputAndSwapWrapper\")]/div"); 
		
		
		WebElement sourcebutton=wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
		
		sourcebutton.click();
		
		
		selectLocation(wd, wait,"Mumbai");//From Location 
		selectLocation(wd, wait,"Pune");//To Location
		
		By searchSuggestionLocator=By.xpath("//button[contains(@class,\"searchButtonWrapper\")]");
		WebElement searchbutton=wait.until(ExpectedConditions.elementToBeClickable(searchSuggestionLocator));		
		searchbutton.click();
		
		By PrimoBusLocator=By.xpath("//div[contains(text(), 'Primo Bus')]");
		WebElement PrimoBus=wait.until(ExpectedConditions.elementToBeClickable(PrimoBusLocator));		
		PrimoBus.click();
		
		
		By tuppleWrapperLocator = By.xpath("//li[contains(@class,\"tupleWrapper\")]");
		    
		By busesNameLocator = By.xpath(".//div[contains(@class,\"travelsName\")]");
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));

		
		By SleeperBusLocator=By.xpath("//div[contains(text(), 'SLEEPER')]");
		WebElement SleeperBus=wait.until(ExpectedConditions.elementToBeClickable(SleeperBusLocator));		
		SleeperBus.click();
		
		
		By SubtitleTextBoxLocator=By.xpath("//span[contains(@class,\"subtitle\")]");
		
		WebElement SubtitleTextBox=null;
				
	    if(wait.until(ExpectedConditions.textToBePresentInElementLocated(SubtitleTextBoxLocator,"buses"))) {		
		
	    SubtitleTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(SubtitleTextBoxLocator));		
	 
	    }
		
	    System.out.println(SubtitleTextBox.getText());
	   
	    JavascriptExecutor js = (JavascriptExecutor)wd;
	    
	    while(true) {
	    	
	    	List<WebElement>rowlist=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
	    	
	        List<WebElement>endofList=wd.findElements(By.xpath("//span[contains(text(),\"End of list\")]"));
	    	
	    	if(!endofList.isEmpty()) {
	    		break;//exit condition for the while loop
	    	}
	    
	    	
	    	js.executeScript("arguments[0].scrollIntoView({behavior:'smooth'})", rowlist.get(rowlist.size()-3));
	    
	    	
	    }
	    
	    
	    List<WebElement>getrowlist=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
	    
	    for(WebElement row:getrowlist) {
	    	String busname= row.findElement(busesNameLocator).getText();
	    	System.out.println(busname);
	    }
	    
	    System.out.println("Total number of buses loaded with Primo and Sleeper : " + getrowlist.size());

	}

	    public static void selectLocation(WebDriver wd, WebDriverWait wait,String locationData) {
		By searchSuggestionSection=By.xpath("//div[contains(@class,\"searchSuggestionWrapper\")]");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionSection));
		
		WebElement searchTextBoxElement=wd.switchTo().activeElement();
		searchTextBoxElement.sendKeys(locationData);
	
		By searchCategoryLocator = By.xpath("//div[contains(@class,\"searchCategory\")]");
		List<WebElement>searchList=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator, 2));
		
		System.out.println(searchList.size());//Gives the list of suggestions to the user
		
		WebElement locationSearchResult=searchList.get(0);
		
				
		By locationNameLocator=By.xpath(".//div[contains(@class,\"listHeader\")]");
		
		List<WebElement> locationList = locationSearchResult.findElements(locationNameLocator);
		
		System.out.println(locationList.size());
		
		for(WebElement location:locationList) 
		{
			
			//System.out.println(location.getText());
		
			String locationName=location.getText();
			
			if(locationName.equals(locationData)) 
			{
				location.click();
				break;
			}
			
			
		}
	

	    }
	
	   
	   
}
