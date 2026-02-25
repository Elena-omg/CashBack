package ru.netology.service;

import static org.junit.Assert.assertEquals;

public class CashBackHackServiceTest {
    CashBackHackService service = new CashBackHackService();

    @org.junit.Test
    public void shouldReturn100WhenAmount900() {
        int actual = service.remain(900);
        int expected = 100;
        assertEquals(expected, actual);
    }

    @org.junit.Test
    public void shouldReturn0WhenAmount1000() {
        int actual = service.remain(1000);
        int expected = 0;
        assertEquals(expected, actual);
    }

    @org.junit.Test
    public void shouldReturn500WhenAmount500() {
        int actual = service.remain(500);
        int expected = 500;
        assertEquals(expected, actual);
    }

    @org.junit.Test
    public void shouldReturn900WhenAmount100() {
        int actual = service.remain(100);
        int expected = 900;
        assertEquals(expected, actual);
    }

    @org.junit.Test
    public void shouldReturn0WhenAmount2000() {
        int actual = service.remain(2000);
        int expected = 0;
        assertEquals(expected, actual);
    }
}

