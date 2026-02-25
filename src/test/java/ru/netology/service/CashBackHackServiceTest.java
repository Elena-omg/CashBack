package ru.netology.service;

import static org.testng.Assert.assertEquals;

public class CashBackHackServiceTest {
    CashBackHackService cashBackHackService = new CashBackHackService();

    private CashBackHackService service;

    @org.testng.annotations.Test
    public void shouldReturn100WhenAmount900() {
        int actual = service.remain(900);
        int expected = 100;
        assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturn0WhenAmount1000() {
        int actual = service.remain(1000);
        int expected = 0;
        assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturn500WhenAmount500() {
        int actual = service.remain(500);
        int expected = 500;
        assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturn900WhenAmount100() {
        int actual = service.remain(100);
        int expected = 900;
        assertEquals(actual, expected);
    }

    @org.testng.annotations.Test
    public void shouldReturn0WhenAmount2000() {
        int actual = service.remain(2000);
        int expected = 0;
        assertEquals(actual, expected);
    }
}




