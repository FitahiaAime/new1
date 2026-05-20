package org.example;

public class TestVehicules {
    static void main() {
        Vehicules V1 = new Vehicules("Ferrari", "Redbalck", 0225545);
        System.out.println(V1.GetAfficherTout());
        System.out.println(V1.Avancer());


        Moto M1 = new Moto("Cross" , "Red bleu", 022222, 5000);
        System.out.println(M1.toString());
    }
}
