package Mymavnpackage.mvntesting;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
       WebDriver driver;
	@FindBy(xpath="//div[@id='nav-link-accountList']")
	private WebElement accountAndList;
	
	@FindBy(linkText="Sign in")
	private WebElement signin;
	
	@FindBy(xpath="//span[text()='Sign Out']")
	private WebElement signout;
	
	@FindBy(id="twotabsearchtextbox")
	private WebElement searchtextbox;
	
	public void hoverOverOnAccountAndList(WebDriver driver)
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(accountAndList).perform();
	}
	public void clickSiginin()
	{
		signin.click();
	}
	public void searchingProduct()
	{
		searchtextbox.sendKeys("shoe"+Keys.ENTER);	
		}
	public void clickSignout()
	{
		signout.click();
	}
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
}
