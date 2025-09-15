package com.juaracoding.pertemuan10.authentications;

import org.testng.annotations.Test;

public class SignInTest {

  @Test()
  public void fillUsernameTest() {
    System.out.println("Test mengisi username");
  }

  @Test(priority = 1)
  public void fillPasswordTest() {
    System.out.println("Test mengisi password");
  }

  @Test(priority = 2)
  public void clickButtonSignIn() {
    System.out.println("Click button signin");
  }
}
