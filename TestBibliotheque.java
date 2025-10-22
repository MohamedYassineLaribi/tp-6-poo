package tp6;

public class TestBibliotheque {
    public static void main(String[] args) {
        bibliotheque biblio = new bibliotheque(10);

        // Ajout de documents variés
        biblio.ajoutDoc(new document("Introduction à Java", 3, 120));
        biblio.ajoutDoc(new article("Intelligence Artificielle", 1, 15, "Dr. Hamed"));
        biblio.ajoutDoc(new livre("Programmation Orientée Objet", 2, 400, "Sami Ben Amor", "ENI"));
        biblio.ajoutDoc(new Periodique("Le Monde Informatique", 4, 30, "Mensuel"));

        // Inventaire général
        biblio.inventaireDoc();

        // Listes spécialisées
        System.out.println("\n=== Liste des livres ===");
        biblio.listeLivres().inventaireDoc();

        System.out.println("\n=== Liste des articles ===");
        biblio.listeArticles().inventaireDoc();

        System.out.println("\n=== Liste des périodiques ===");
        biblio.listePeriodiques().inventaireDoc();

        System.out.println("\n=== Suppression du document numéro 2 ===");
        biblio.supprimDoc(1);
        biblio.inventaireDoc();
    }
}

