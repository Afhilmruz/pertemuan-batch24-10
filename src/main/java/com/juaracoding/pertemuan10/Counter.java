package com.juaracoding.pertemuan10;

public class Counter {
  private int count = 0;

  public int getCount() {
    return count;
  }

  public void setCount(int count) {
    this.count = count;
  }

  public void increment() {
    count = count + 1;
  }

  public void decrement() {
    count = count - 1;
  }

}
