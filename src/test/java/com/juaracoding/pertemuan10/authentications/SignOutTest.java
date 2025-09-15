package com.juaracoding.pertemuan10.authentications;

import org.testng.annotations.Test;

public class SignOutTest {

  @Test()
  public void clickMenuProfile() {
    System.out.println("Click menu profile");
  }

  @Test(priority = 1)
  public void makeSureSignOutLinkAvailable() {
    System.out.println("Make sure signout link available");
  }

  @Test(priority = 2)
  public void clickLinkSignOut() {
    System.out.println("Click link signout");
  }

  @Test(priority = 3)
  public void makeSureSignedOut() {
    System.out.println("Back to signin page again");
  }
}
