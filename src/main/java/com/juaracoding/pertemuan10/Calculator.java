package com.juaracoding.pertemuan10;

public class Calculator {

  public int add(int a, int b) throws InterruptedException {
    Thread.sleep(4000);
    return a + b;
  }

  public int substract(int a, int b) {
    return a - b;
  }
}
