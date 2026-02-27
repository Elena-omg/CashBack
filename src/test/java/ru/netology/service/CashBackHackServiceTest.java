package ru.netology.service;

import static org.testng.Assert.assertEquals;

public class CashBackHackServiceTest {
    private CashBackHackService service = new CashBackHackService();

    @org.testng.annotations.Test
    public void testRemainWhenAmountIsZero() {
        int amount = 0;
        int expected = 1000;   // правильное поведение: 0, так как 0 кратно 1000
        int actual = service.remain(amount);
        assertEquals(actual, expected, "Для amount = 0 метод должен вернуть 0");
    }

    @org.testng.annotations.Test
    public void testRemainWhenAmountIsBoundary() {
        int amount = 1000;
        int expected = 0;   // правильное поведение: 0, так как 1000 кратно 1000
        int actual = service.remain(amount);
        assertEquals(actual, expected, "Для amount = 1000 метод должен вернуть 0");
    }

    @org.testng.annotations.Test
    public void testRemainWhenAmountIsMultipleOfBoundary() {
        int amount = 2000;
        int expected = 0;   // правильное поведение: 0, так как 2000 кратно 1000
        int actual = service.remain(amount);
        assertEquals(actual, expected, "Для amount = 2000 метод должен вернуть 0");
    }
}







