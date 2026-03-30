import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurNotes {

    public static void main(String[] args) {
        try {
            INotes notes = new NotesImpl();

            Registry registry = LocateRegistry.createRegistry(1099);

            registry.rebind("NotesService", notes);

            System.out.println("Serveur Notes prêt...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
