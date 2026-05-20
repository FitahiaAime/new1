package org.example;

public class Moto  extends Vehicules{
    int vitesse;

    Moto(String nom, String couleur, int numero, int Vitesse) {
        super(nom, couleur, numero);
        this.vitesse = vitesse ;
    }
    @Override
    public String toString() {
        return vitesse + nom + couleur+ numero;

    }
}
