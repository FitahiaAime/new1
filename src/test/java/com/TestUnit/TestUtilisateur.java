package com.TestUnit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestUtilisateur {
    @Test
    void testutil() {
        Utilisateur u = new Utilisateur();
        boolean test = u.estMajeur(12);
        assertEquals(20, test);
    }
}
