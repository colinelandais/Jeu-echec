package jeu;

import fonction.*;
import pieces.* ;

public class Echiquier extends Plateau {

    public Echiquier() {
        super(8, 8); // dimensions d'un échiquier
    }

    @Override
    protected void conditionsInitiales() {

        // Tour
        ajoute(new Tour(false), new Position("A1")); // false (estNoir) -> donc pièce blanche
        ajoute(new Tour(true), new Position("A8")); // true (estNoir) -> donc pièce noire
        ajoute(new Tour(false), new Position("H1"));
        ajoute(new Tour(true), new Position("H8"));

        // Cavalier
        ajoute(new Cavalier(false), new Position("B1"));
        ajoute(new Cavalier(true), new Position("B8"));
        ajoute(new Cavalier(false), new Position("G1"));
        ajoute(new Cavalier(true), new Position("G8"));

        // Fou
        ajoute(new Fou(false), new Position("C1"));
        ajoute(new Fou(true), new Position("C8"));
        ajoute(new Fou(false), new Position("F1"));
        ajoute(new Fou(true), new Position("F8"));

        //Reine
        ajoute(new Reine(false), new Position("D1"));
        ajoute(new Reine(true), new Position("D8"));

        //Roi
        ajoute(new Roi(false), new Position("E1"));
        ajoute(new Roi(true), new Position("E8"));

        //Pion
        ajoute(new Pion(false), new Position("A2"));
        ajoute(new Pion(false), new Position("B2"));
        ajoute(new Pion(false), new Position("C2"));
        ajoute(new Pion(false), new Position("D2"));
        ajoute(new Pion(false), new Position("E2"));
        ajoute(new Pion(false), new Position("F2"));
        ajoute(new Pion(false), new Position("G2"));
        ajoute(new Pion(false), new Position("H2"));

        ajoute(new Pion(true), new Position("A7"));
        ajoute(new Pion(true), new Position("B7"));
        ajoute(new Pion(true), new Position("C7"));
        ajoute(new Pion(true), new Position("D7"));
        ajoute(new Pion(true), new Position("E7"));
        ajoute(new Pion(true), new Position("F7"));
        ajoute(new Pion(true), new Position("G7"));
        ajoute(new Pion(true), new Position("H7"));

    }

}