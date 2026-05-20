package com.TestUnit;

import org.junit.jupiter.api.Test;

import javax.xml.transform.Result;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class CalculTest {
    @Test
    void TestCalcul() {
        Calcul c = new Calcul();
        int calc = c.multiply(2,5);
        assertEquals(10,calc);

    }

}
