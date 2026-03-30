import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Map;
import java.util.Scanner;
public class ClientEnseignant {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            INotes notes = (INotes) registry.lookup("NotesService");
            Scanner sc = new Scanner(System.in);
            int choix;
            do {
                System.out.println("\n1. Ajouter une note");
                System.out.println("2. Consulter une note");
                System.out.println("3. Afficher toutes les notes");
                System.out.println("4. Quitter");

                System.out.print("Choix : ");
                choix = sc.nextInt();
                sc.nextLine();

                if (choix == 1) {
                    System.out.print("Nom étudiant : ");
                    String nom = sc.nextLine();

                    System.out.print("Note : ");
                    double note = sc.nextDouble();
                    sc.nextLine();

                    notes.ajouterNote(nom, note);

                } else if (choix == 2) {
                    System.out.print("Nom étudiant : ");
                    String nom = sc.nextLine();

                    double res = notes.getNote(nom);

                    if (res == -1) {
                        System.out.println("Aucune note trouvée.");
                    } else {
                        System.out.println("Note : " + res);
                    }

                } else if (choix == 3) {
                    Map<String, Double> liste = notes.getToutesLesNotes();

                    if (liste.isEmpty()) {
                        System.out.println("Aucune note enregistrée.");
                    } else {
                        System.out.println("Liste des notes :");
                        for (String e : liste.keySet()) {
                            System.out.println(e + " : " + liste.get(e));
                        }
                    }
                }

            } while (choix != 4);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}