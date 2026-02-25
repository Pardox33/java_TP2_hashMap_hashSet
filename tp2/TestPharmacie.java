import java.util.*;

public class TestPharmacie {
    public static void main(String[] args) {
        DossierPharmacie dp = new DossierPharmacie("Pharmacie Menzel Bouzelfa");

        String[] ord1 = { "Doliprane", "Efferalgan" };
        String[] ord2 = { "Doliprane", "Efferalgan", "Spasfon" };
        String[] ord3 = { "Doliprane", "Efferalgan", "Spasfon", "panadol extra" };

        dp.nouveauPatient("John Jack Rousseau", ord1);
        dp.nouveauPatient("allissa", ord2);
        dp.nouveauPatient("Hannabal", ord3);
        dp.nouveauPatient("John Jack Rousseau", ord3);

        dp.ajoutMedicament("allissa", "Aspirine");
        dp.ajoutMedicament("Beethoven", "Aspirine");

        System.out.println("\n Afficher un patient:");
        dp.affichePatient("Hannabal");

        System.out.println("\n Afficher tous les patients de la pharmacie:");
        dp.affiche();

        System.out.println("\nAfficher les patients qui ont le médicament Spasfon:");
        Collection<String> patientsAvecSpasfon = dp.affichePatientsAvecMedicament("Spasfon");

        for (String nom : patientsAvecSpasfon) {
            System.out.println(nom);
        }
    }
}