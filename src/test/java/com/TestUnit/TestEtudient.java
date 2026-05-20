package com.TestUnit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestEtudient {
    @Test
    void  testEtude() {
        Etudient E = new Etudient("fitahia", 20);
        String result = E.getNom();
        assertEquals("fitahia", result);
    }
}
