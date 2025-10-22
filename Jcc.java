package dspoo2122;

public class Jcc {
    private Film[] competition;
    private int annee;
    private final int NBFMAX = 30;
    private int nbF;

    // Constructeur
    public Jcc(int taille, int annee) {
        if (taille > NBFMAX) taille = NBFMAX;
        competition = new Film[taille];
        this.annee = annee;
        nbF = 0;
    }

    // Ajouter un film
    public void ajoutFilm(Film f) {
        if (nbF < competition.length) {
            competition[nbF++] = f;
        } else {
            System.out.println("La compétition est au complet");
        }
    }

    // Lister tous les films
    public void listeFilmsJCC() {
        System.out.println("Films en compétition JCC " + annee + ":");
        for (int i = 0; i < nbF; i++) {
            System.out.println((i + 1) + ". " + competition[i].toString());
        }
    }

    // Calcul du total des ventes
    public float totalVenteBilletsJCC() {
        float total = 0;
        for (int i = 0; i < nbF; i++) {
            total += competition[i].totalVenteBillets();
        }
        return total;
    }

    // Méthode main
    public static void main(String[] args) {
        Jcc jcc2021 = new Jcc(30, 2021);

        // Création des films
        Film film1 = new Film("Le dernier refuge", "Ousman", "Mali", 86);
        film1.setNbPlacesReservees(30);

        Film film2 = new Film("Insurrection", "Jilani Saadi", "Tunisie", 105);
        film2.setNbPlacesReservees(45);

        // Ajout des films
        jcc2021.ajoutFilm(film1);
        jcc2021.ajoutFilm(film2);

        // Affichage des films
        jcc2021.listeFilmsJCC();

        // Calcul et affichage du total des ventes
        float totalVentes = jcc2021.totalVenteBilletsJCC();
        System.out.println("Montant total des ventes de billets: " + totalVentes + " DT");
    }
}


