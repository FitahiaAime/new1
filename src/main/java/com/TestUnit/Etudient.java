package com.TestUnit;

public class Etudient {
    private String nom;
    private int age;

    Etudient(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    public String getNom(){
        return nom;
    }
    public int getAge() {
        return age;
    }
}
