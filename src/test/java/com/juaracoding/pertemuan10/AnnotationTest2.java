package com.juaracoding.pertemuan10;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationTest2 {

  // @BeforeTest
  // public void beforeTest() {
  // System.out.println("beforetest2");
  // }

  @BeforeClass
  public void beforeClass() {
    System.out.println("beforeclass2");
  }

  @BeforeMethod
  public void beforeMethod() {
    System.out.println("beforemethod2");
  }

  @Test()
  public void test01() {
    System.out.println("AnnotationTest2: " + CounterBuilder.builder().getCount());
    System.out.println("Test 01 2");
  }

  @Test()
  public void test02() {
    System.out.println("Test 02 2");
  }

  @AfterMethod
  public void afterMethod() {
    System.out.println("aftermethod 2");
  }

  @AfterClass
  public void afterClass() {
    System.out.println("afterclass 2");
  }

  // @AfterTest
  // public void afterTest() {
  // System.out.println("aftertest 2");
  // }
}
