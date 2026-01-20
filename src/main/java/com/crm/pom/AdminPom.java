package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {
	
	
	 @FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
		private WebElement add;
	 
	 @FindBy(xpath="//div[@class='oxd-select-text--after']")
	 private WebElement User_role;
	 
	 @FindBy(xpath="(//div[@class='oxd-select-text--after'])[2]")
	 private WebElement status;
	 @FindBy(xpath="//input[@type='password']")
	 private WebElement password;
	 @FindBy(xpath="//div[@class='oxd-autocomplete-wrapper']")
	 private WebElement employee_name;
	 @FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	 private WebElement username;
	 @FindBy(xpath="(//input[@type='password')[2]")
	 private WebElement confirm_password;
	 @FindBy(xpath="//button[@type='submit' and text()=' save ']")
	 private WebElement save;
	 
	 
	 
	 

	 public AdminPom(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
	 
	 public WebElement add() {
			return add;
			
		}
		public WebElement Userrole() {
			return User_role;
			
		}
		public WebElement status() {
			return status;
			
		}
		
		public WebElement password() {
			return password;
			
		}
		
		public WebElement employee_name() {
			return employee_name;
			
		}
		
		public WebElement username() {
			return username;
			
		}
		
		public WebElement confirm_password() {
			return confirm_password;
			
		}
		
		
		public WebElement save() {
			return save;
			
		}
		
		
	 
	 
	 
	 
	 
	 
	 
	 

}
