package com.example.chemapp;

public class ChemUtils {
    public static double calcMol(double mass, double molarMass) {
        return mass / molarMass;
    }

    public static double calcConcentration(double mol, double volumeL) {
        return mol / volumeL;
    }
}
