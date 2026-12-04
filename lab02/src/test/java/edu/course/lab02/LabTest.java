package edu.course.lab02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LabTest {
  @Test
  void account() {
    BankAccount a = new BankAccount(10);
    a.deposit(5);
    a.withdraw(4);
    assertEquals(11, a.getBalance());
    assertThrows(IllegalArgumentException.class, () -> a.withdraw(12));
  }

  @Test
  void model() {
    double[] values = {2, 4};
    DataSample sample = new DataSample("S1", "cat", SampleStatus.NEW, values);
    values[0] = 10;
    assertEquals(3, sample.averageFeature());
    sample.features()[0] = 10;
    assertEquals(2, sample.features()[0]);
    sample.changeStatus(SampleStatus.READY);
    assertTrue(sample.isReady());
  }

  @Test
  void invalid() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new DataSample("", "cat", SampleStatus.NEW, new double[0]));
    assertThrows(
        IllegalArgumentException.class,
        () -> new DataSample("S", "cat", SampleStatus.NEW, new double[] {Double.NaN}));
  }
}
