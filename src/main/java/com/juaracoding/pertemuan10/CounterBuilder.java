package com.juaracoding.pertemuan10;

public class CounterBuilder {
  private static Counter counter;

  public static Counter builder() {
    if (counter == null) {
      counter = new Counter();
    }

    return counter;
  }

  public static void close() {
    if (counter != null) {
      counter = null;
    }
  }
}