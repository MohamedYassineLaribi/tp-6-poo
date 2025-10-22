package dspoo2122;

import java.util.Scanner;

public class Documentaire extends Film {
    private String sujet;
    private static float tarif = 2.0f;

    public Documentaire(String titre, String r, String pays, int d, String sujet) {
        super(titre, r, pays, d);
        this.sujet = sujet;
    }

    @Override
    public String toString() {
        return super.toString() + " – Sujet: " + sujet;
    }

    @Override
    public float totalVenteBillets() {
        Scanner sc = new Scanner(System.in);
        int nbEtudiants = -1;

        do {
            System.out.print("Entrez le nombre de billets étudiants pour le documentaire \"" + titre + "\" (max " + getNbPlacesReservees() + ") : ");
            nbEtudiants = sc.nextInt();
            if (nbEtudiants < 0 || nbEtudiants > getNbPlacesReservees()) {
                System.out.println("Erreur : le nombre doit être entre 0 et " + getNbPlacesReservees());
            }
        } while (nbEtudiants < 0 || nbEtudiants > getNbPlacesReservees());

        return getNbPlacesReservees() * tarif; // tarif unique pour tous
    }
}

