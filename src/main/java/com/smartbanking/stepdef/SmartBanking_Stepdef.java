package com.smartbanking.stepdef;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.smartbanking.Interface.SmartBanking_Interface;
import com.smartbanking.pagefactory.SmartBanking_PageFactory;

public class SmartBanking_Stepdef implements SmartBanking_Interface 
{
	WebDriver driver;
	SmartBanking_PageFactory pom = new SmartBanking_PageFactory();

	@Override
	public void Login() {
		
		driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
       
        driver.navigate().to(pom.getURL());
        driver.findElement(By.name(pom.getUsername_xpath())).sendKeys(pom.getUsername());
        driver.findElement(By.name(pom.getPassword_xpath())).sendKeys(pom.getPassword());
        driver.findElement(By.xpath(pom.getLogin_xpath())).click();
        
        try {
			boolean logout_button = driver.findElement(By.xpath(pom.getLogout_xpath())).isDisplayed();
			System.out.println("Logout Button is visible : "+logout_button);
		} catch (Exception e) {}
        
        
        
        	
		
	}

	@Override
	public void Account() 
	{
		driver.findElement(By.xpath(pom.getAccount_xpath())).click();
		
		List<WebElement> row = driver.findElements(By.xpath(pom.getRow_xpath()));
		
		for(WebElement r : row)
			
		{
			List<WebElement> col = r.findElements(By.tagName(pom.getCol_tagName()));
			
			for(WebElement c : col)
			{
				System.out.print(c.getText()+"     ");
				
			}
			
			
			System.out.println();
		 
		}
		
		 driver.quit();
		
	}

}
