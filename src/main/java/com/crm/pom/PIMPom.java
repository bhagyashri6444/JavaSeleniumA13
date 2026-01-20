package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMPom {
	

	 @FindBy(css="[class='oxd-main-menu-item active']")
		private WebElement PIM;
	 
	 @FindBy(css="[class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']")
		private WebElement Name;
	 
	 @FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
		private WebElement ID;
	 
	 @FindBy(xpath="(//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow'])[1]")
		private WebElement dropdown;
	 
	 
	 @FindBy(xpath="(//input[@placeholder='Type for hints...'])[2]")
		private WebElement Name2;
	 
	 @FindBy(xpath="(//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow'])[3]")
		private WebElement Job;
	 
	 @FindBy(css="[type='submit']")
		private WebElement Search;
	 
	 @FindBy(css="[type='reset']")
		private WebElement reset;
	 
	 @FindBy(css="[class='oxd-button oxd-button--medium oxd-button--secondary']")
		private WebElement add;
	 @FindBy(xpath="(//button[@class='oxd-icon-button oxd-table-cell-action-space'])[2]")
		private WebElement delete;
	 
	 @FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--label-danger orangehrm-button-margin']")
		private WebElement delete_yes;
	 
	 @FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--ghost orangehrm-button-margin']")
		private WebElement No_cancle;
	 @FindBy(xpath="(//i[@class='oxd-icon bi-pencil-fill'])[1]")
		private WebElement edit;
	 @FindBy(xpath="(//button[@class='oxd-pagination-page-item oxd-pagination-page-item--page'])[1]")
		private WebElement click2;
	 
	 @FindBy(css="[class='oxd-pagination-page-item oxd-pagination-page-item--previous-next']")
		private WebElement click_next;
	 
	 @FindBy(xpath="(//button[@class='oxd-pagination-page-item oxd-pagination-page-item--previous-next'])[1]")
		private WebElement click_back;
	 
	 @FindBy(xpath="//a[text()='Add Employee']")
		private WebElement Add_Emp;
	 @FindBy(xpath="//a[text()='Optional Fields']")
		private WebElement Optional_field;
	 
	 @FindBy(xpath="//a[text()='Custom Fields']")
		private WebElement Custom_field;
	 
	 @FindBy(xpath="//a[text()='Data Import']")
		private WebElement data_import;
	 
	 
	 @FindBy(xpath="//a[text()='Reporting Methods']")
		private WebElement reporting;
	 
	 
	 @FindBy(xpath="//a[text()='Termination Reasons']")
		private WebElement termination;
	 
	 
	 
	 
	 
	 
	 
	 
	 public PIMPom(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		public WebElement PIM() {
			return PIM;
		}
		public WebElement Name() {
			return Name;
		}
		public WebElement ID() {
			return ID;
		}
		public WebElement dropdown() {
			return dropdown;
		}
		public WebElement Name2() {
			return Name2;
		}

        public WebElement Job() {
	       return Job;
        }
        public WebElement Search() {
 	       return Search;
        }
        public WebElement reset() {
   	       return reset;
        }
        public WebElement add() {
 	       return add;
        }
        public WebElement delete() {
   	       return delete;
        }
        public WebElement delete_yes() {
 	       return delete_yes;
      }
        public WebElement No_cancle() {
   	       return No_cancle;
        }
        public WebElement edit() {
 	       return edit;
      }
        public WebElement click2() {
   	       return click2;
        }
        public WebElement clicknext() {
 	       return click_next;
      }
        public WebElement clickback() {
   	       return click_back;
        }
        
        public WebElement Add_Emp() {
 	       return Add_Emp;
      }
        public WebElement Optional_field() {
   	       return Optional_field;
        }
        public WebElement Custom_field() {
 	       return Custom_field;
      }
      
        public WebElement data_import() {
   	       return data_import;
        }
        public WebElement reporting() {
 	       return reporting;
      }
        
        public WebElement termination() {
 	       return termination;
      }
          
        
          
	       
   	       

			
		



}
