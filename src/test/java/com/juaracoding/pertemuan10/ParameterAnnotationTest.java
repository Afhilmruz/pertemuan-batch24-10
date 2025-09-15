package com.juaracoding.pertemuan10;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ParameterAnnotationTest {

  @Test(timeOut = 3000)
  public void dashboardTest() throws InterruptedException {
    Calculator calculator = new Calculator();
    int expected = 30;
    int actual = calculator.add(10, 20);
    Assert.assertEquals(actual, expected);
  }

  @Test(enabled = false)
  public void signinTest() {
    System.out.println("SignIn Test");
  }
}
