package com.juaracoding.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class OpenNewAccountPage {
 private WebDriver driver;
  private By typeBy = By.xpath("//select[@id='type']");
  private By fromAccountIdBy = By.xpath("//select[@id='fromAccountId']");
  private By buttonOpenNewAccountBy = By.xpath("//input[@type='button' and @value = 'Open New Account']");
  private By openAccountResultBy = By.xpath("//div[@id='openAccountResult']/h1");
  private By newAccountIdBy = By.xpath("//a[@id='newAccountId']");
  
  public OpenNewAccountPage(WebDriver driver) {
    this.driver = driver;
  }

  public void setSelectType(String type) {
    new Select(driver.findElement(typeBy)).selectByVisibleText(type);
  }

  public void setSelectAccountId(String accountID) {
    new Select(driver.findElement(fromAccountIdBy)).selectByVisibleText(accountID);
  }

  public void clickOpenNewAccount() {
    driver.findElement(buttonOpenNewAccountBy).click();
  }

  public String getOpenAccountResult() {
    return driver.findElement(openAccountResultBy).getText();
  }

  public String getNewAccountId() {
    return driver.findElement(newAccountIdBy).getText();
  }

}
