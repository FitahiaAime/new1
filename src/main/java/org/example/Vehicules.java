package org.example;

public class Vehicules {
    String nom;
    String couleur;
    int numero;

    Vehicules(String nom, String couleur,int numero) {
        this.nom = nom;
        this.couleur = couleur;
        this.numero = numero;
    }

    public String Avancer() {
        return "bonjour" + nom + numero;
    }

    public String GetAfficherTout() {
        return nom + numero
                + "fixes" ;
    }

}
