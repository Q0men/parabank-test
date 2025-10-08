package com.juaracoding.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;

public class HomePage {
      private WebDriver driver;
  private By byRegisterLink = By.linkText("Register");

  public HomePage(WebDriver driver) {
    this.driver = driver;
     this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  }

  public void clickRegisterLink() {
    driver.findElement(byRegisterLink).click();
  }
  
}
