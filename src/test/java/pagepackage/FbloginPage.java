package pagepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FbloginPage {
	
	
	WebDriver driver;
	//Locating Login button
	By loginBtn=By.name("login");
    //Locating Email id Text box
    By emailIdField=By.id("email");
    //Locating password Text box
    By psswd=By.id("pass");

    //Initializing the Objects

    public FbloginPage(WebDriver driver)

    {

               this.driver=driver;

    }

//Clicking on Login button

    public void clickLoginBtn()

    {
    	 driver.findElement(loginBtn).click();
                

    }



    //Specifiying email and psswd

    public void setvalues (String UN,String PWD)

    {

            driver.findElement(emailIdField).sendKeys(UN);   
            driver.findElement(psswd).sendKeys(PWD);
            
    }

    

}
