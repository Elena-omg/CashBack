package ru.netology.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CashBackHackServiceTest {
    CashBackHackService service = new CashBackHackService();

    @Test
    public void shouldReturn1000WhenAmountIsZero() {
        int amount = 0;
        int expected = 1000;
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }
    @Test
    void shouldReturn500WhenAmountIs500() {
        int amount = 500;
        int expected = 500; // 1000 - 500 = 500
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }
    @Test
    void shouldReturn1WhenAmountIs999() {
        int amount = 999;
        int expected = 1; // 1000 - 999 = 1
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }
    @Test
    void shouldReturn1000WhenAmountIs1000() {
        int amount = 1000;
        int expected = 1000; // 1000 % 1000 = 0, 1000 - 0 = 1000
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }
    @Test
    void shouldReturn999WhenAmountIs1001() {
        int amount = 1001;
        int expected = 999; // 1000 - (1001 % 1000) = 1000 - 1 = 999
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }

    @Test
    void shouldReturn500WhenAmountIs1500() {
        int amount = 1500;
        int expected = 500; // 1500 % 1000 = 500, 1000 - 500 = 500
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }

    @Test
    void shouldReturn1000WhenAmountIs2000() {
        int amount = 2000;
        int expected = 1000; // 2000 % 1000 = 0, 1000 - 0 = 1000
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }

    @Test
    void shouldReturn1WhenAmountIs1999() {
        int amount = 1999;
        int expected = 1; // 1999 % 1000 = 999, 1000 - 999 = 1
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }
}

