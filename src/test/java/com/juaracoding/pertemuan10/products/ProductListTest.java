package com.juaracoding.pertemuan10.products;

import org.testng.annotations.Test;

public class ProductListTest {

  @Test()
  public void mustBeSignIn() {
    System.out.println("Must be logged in");
  }

  @Test(dependsOnMethods = { "mustBeSignIn" })
  public void makeSureProductShowInInventoryPage() {
    System.out.println("Make sure product show in inventory page");
  }

}
