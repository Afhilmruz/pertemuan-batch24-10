package com.juaracoding.pertemuan10;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionTest {
  private Calculator calculator1;
  private Calculator calculator2;

  @Test
  public void testNullable() {
    Assert.assertNull(calculator1);
  }

  @Test
  public void testNotNullable() {
    calculator2 = new Calculator();
    Assert.assertNotNull(calculator2);
}
}