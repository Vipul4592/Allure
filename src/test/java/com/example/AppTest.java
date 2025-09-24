package com.example;

import org.testng.annotations.Test;
import io.qameta.allure.Description;

import static org.testng.Assert.assertEquals;

public class AppTest {

    @Test
    @Description("Simple test to check addition")
    public void testAddition() {
        int a = 5;
        int b = 10;
        int sum = a + b;
        assertEquals(sum, 15, "Sum should be 15");
    }
}