import java.util.*;

public class DossierPharmacie {
    private String nom;
    private HashMap<String, Patient> patients;

    public DossierPharmacie(String n) {
        nom = n;
        patients = new HashMap<String, Patient>();
    }

    void nouveauPatient(String nom, String[] ord) {
        String nomMin = nom.toLowerCase();
        if (patients.containsKey(nomMin)) {
            System.out.println("Patient(e):" + nomMin + " déjà ajouté(e)");
        } else {
            Patient p = new Patient(nom);
            for (String med : ord) {
                p.ajoutMedicament(med);
            }
            patients.put(nomMin, p);
        }
    }

    public boolean ajoutMedicament(String nom, String m) {
        String nomMin = nom.toLowerCase();
        if (patients.containsKey(nomMin)) {
            patients.get(nomMin).ajoutMedicament(m);
            return true;
        } else {
            System.out.println("Patient(e):" + nomMin + " non trouvé(e)");
            return false;
        }
    }

    public void affichePatient(String nom) {
        String nomMin = nom.toLowerCase();
        if (patients.containsKey(nomMin)) {
            patients.get(nomMin).affiche();
        } else {
            System.out.println("Patient(e):" + nomMin + " non trouvé(e)");
        }
    }

    public void affiche() {
        System.out.println("Dossier Pharmacie : " + nom);
        for (Patient p : patients.values()) {
            p.affiche();
        }
    }

    public Collection<String> affichePatientsAvecMedicament(String m ){
        Collection<String> patientsAvecMedicament = new ArrayList<String>();
        for (Patient p : patients.values()) {
            if (p.contientMedicament(m)) {
                patientsAvecMedicament.add(p.getNom());
            }
        }
        return patientsAvecMedicament;
    }
}
