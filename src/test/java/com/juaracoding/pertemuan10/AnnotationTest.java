package com.juaracoding.pertemuan10;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationTest {

  @BeforeTest
  public void beforeTest() {
    System.out.println("beforetest");
  }

  @BeforeClass
  public void beforeClass() {
    System.out.println("beforeclass");
  }

  @BeforeMethod
  public void beforeMethod() {
    System.out.println("beforemethod");
  }

  @Test()
  public void test01() {
    System.out.println("Test 01");
  }

  @Test()
  public void test02() {
    Counter counter = CounterBuilder.builder();
    counter.increment();
    counter.increment();
    counter.increment();
    counter.increment();
    counter.increment();
    System.out.println("Test 02");
  }

  @AfterMethod
  public void afterMethod() {
    System.out.println("aftermethod");
  }

  @AfterClass
  public void afterClass() {
    System.out.println("afterclass");
  }

  @AfterTest
  public void afterTest() {
    System.out.println("aftertest");
  }
}
