package com.juaracoding.pertemuan10;

import org.testng.annotations.Test;

public class AuthenticationTest {
  @Test()
  public void signinTest() {
    System.out.println("===== SigninTest =====");
    System.out.println("Test mengisi username");
    System.out.println("Test mengisi password");
    System.out.println("Click button signin");
  }

  @Test
  public void signoutTest() {
    System.out.println("===== SignoutTest =====");
    System.out.println("Click menu profile");
    System.out.println("Make sure signout link available");
    System.out.println("Click link signout");
    System.out.println("Back to signin page again");
  }
}
