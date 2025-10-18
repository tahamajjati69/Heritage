package test;

import java.util.Scanner;
import entities.*;

public class TestBibliotheque {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrer la capacité de la bibliothèque : ");
        int n = sc.nextInt();
        sc.nextLine(); 

        Bibliotheque biblio = new Bibliotheque(n);

        biblio.ajouter(new Roman("Les Misérables", "Victor Hugo", 1200, 45.0));
        biblio.ajouter(new Manuel("Maths Sup", "Dupont", 350, "Terminale"));

        int choix;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Afficher les documents");
            System.out.println("2. Ajouter un document");
            System.out.println("3. Supprimer un document");
            System.out.println("4. Rechercher un document par numéro");
            System.out.println("5. Afficher les auteurs");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    biblio.afficherDocuments();
                    break;

                case 2:
                    System.out.println("Type de document (1: Roman, 2: Manuel, 3: Revue, 4: Dictionnaire) : ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Titre : ");
                    String titre = sc.nextLine();

                    switch (type) {
                        case 1:
                            System.out.print("Auteur : ");
                            String auteurR = sc.nextLine();
                            System.out.print("Nb pages : ");
                            int pagesR = sc.nextInt();
                            System.out.print("Prix : ");
                            double prix = sc.nextDouble();
                            biblio.ajouter(new Roman(titre, auteurR, pagesR, prix));
                            break;

                        case 2:
                            System.out.print("Auteur : ");
                            String auteurM = sc.nextLine();
                            System.out.print("Nb pages : ");
                            int pagesM = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Niveau : ");
                            String niveau = sc.nextLine();
                            biblio.ajouter(new Manuel(titre, auteurM, pagesM, niveau));
                            break;

                        case 3:
                            System.out.print("Mois : ");
                            String mois = sc.nextLine();
                            System.out.print("Année : ");
                            int annee = sc.nextInt();
                            biblio.ajouter(new Revue(titre, mois, annee));
                            break;

                        case 4:
                            System.out.print("Langue : ");
                            String langue = sc.nextLine();
                            biblio.ajouter(new Dictionnaire(titre, langue));
                            break;
                    }
                    break;

                case 3:
                    System.out.print("Entrer le numéro d’enregistrement du document à supprimer : ");
                    int numSup = sc.nextInt();
                    Document d = biblio.document(numSup);
                    if (d != null && biblio.supprimer(d))
                        System.out.println("Document supprimé.");
                    else
                        System.out.println("Document introuvable !");
                    break;

                case 4:
                    System.out.print("Numéro d’enregistrement : ");
                    int num = sc.nextInt();
                    Document doc = biblio.document(num);
                    System.out.println(doc != null ? doc : "Aucun document trouvé.");
                    break;

                case 5:
                    biblio.afficherAuteurs();
                    break;
            }
        } while (choix != 0);

        sc.close();
        System.out.println("Programme terminé.");
    }
}
