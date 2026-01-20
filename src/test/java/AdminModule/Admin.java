package AdminModule;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.javaUtility.GenerateDynamicData;
import com.crm.pom.AdminPom;
import com.crm.pom.HomepagePom;

public class Admin  extends HomePageBase{
	@Test
	public void tc_0020() throws EncryptedDocumentException, IOException, InterruptedException {
		HomepagePom home=new HomepagePom(driver);
		home.admin().click();
		AdminPom admin=new AdminPom(driver);
		admin.add().click();
		Actions act= new Actions(driver);
		act.click(admin.Userrole()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		act.click(admin.status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String password=ReadFromExcel.single("Sheet1",1,2);
		admin.password().sendKeys(password);
		String empName=ReadFromExcel.single("Sheet1", 1, 3);
		admin.employee_name().sendKeys(empName);
		Thread.sleep(2000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
        String username=GenerateDynamicData.dynamicName(ReadFromExcel.single("Sheet1", 1, 4));
        System.out.println(username);
        admin.username().sendKeys(username);
        admin.confirm_password().sendKeys(password);
        admin.save().click();
        List<WebElement> adminuser = driver.findElements(By.xpath("//div[text()='"+username+"']"));
		assertTrue(adminuser.size()>0,"Admin is not created");
		Reporter.log("Admin is created Successfully.....",true);
		
	}

}
