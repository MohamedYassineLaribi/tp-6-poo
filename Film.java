package dspoo2122;

import java.util.Scanner;

public class Film {
    protected String titre;
    protected String realisateur;
    protected String PaysOrigine;
    protected int duree;
    private int NbPlacesReservees;

    // Constructeur
    public Film(String titre, String r, String pays, int d) {
        this.titre = titre;
        this.realisateur = r;
        this.PaysOrigine = pays;
        this.duree = d;
    }

    // Getter et Setter
    public int getNbPlacesReservees() {
        return NbPlacesReservees;
    }

    public void setNbPlacesReservees(int nbPlacesReservees) {
        this.NbPlacesReservees = nbPlacesReservees;
    }

    // toString()
    @Override
    public String toString() {
        return titre + " de " + realisateur + " (" + PaysOrigine + ") - " + duree + "min.";
    }

    // totalVenteBillets avec saisie au clavier
    public float totalVenteBillets() {
        Scanner sc = new Scanner(System.in);
        int nbEtudiants = -1;

        do {
            System.out.print("Entrez le nombre de billets étudiants pour le film \"" + titre + "\" (max " + NbPlacesReservees + ") : ");
            nbEtudiants = sc.nextInt();
            if (nbEtudiants < 0 || nbEtudiants > NbPlacesReservees) {
                System.out.println("Erreur : le nombre doit être entre 0 et " + NbPlacesReservees);
            }
        } while (nbEtudiants < 0 || nbEtudiants > NbPlacesReservees);

        int nbPublic = NbPlacesReservees - nbEtudiants;
        return nbEtudiants * 2 + nbPublic * 3;
    }
}

