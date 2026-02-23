package ru.netology.service;

public class CashBackHackServiceTest {
    CashBackHackService cashBackHackService = new CashBackHackService();

    private CashBackHackService service;

    @org.testng.annotations.Test
    public void shouldReturnZeroWhenAmountIsZero() {
        int amount = 0;
        int expected = 1000;
        int actual = service.remain(amount);
        org.testng.Assert.assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturnDifferenceWhenAmountLessThanBoundary() {
        int amount = 500;
        int expected = 500;
        int actual = service.remain(amount);
        org.testng.Assert.assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturnZeroWhenAmountEqualsBoundary() {
        int amount = 1000;
        int expected = 0;
        int actual = service.remain(amount);
        org.testng.Assert.assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturnCorrectRemainWhenAmountJustAboveBoundary() {
        int amount = 1001;
        int expected = 999;
        int actual = service.remain(amount);
        org.testng.Assert.assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturnZeroWhenAmountIsMultipleOfBoundary() {
        int amount = 2000;
        int expected = 0;
        int actual = service.remain(amount);
        org.testng.Assert.assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturnCorrectRemainForRandomAmount() {
        int amount = 1500;
        int expected = 500;
        int actual = service.remain(amount);
        org.testng.Assert.assertEquals(actual, expected);
    }
}




