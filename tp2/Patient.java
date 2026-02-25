import java.util.*;

class Patient {
    private String nom;
    private Set<String> ordonnance;

    public Patient(String n) {
        nom = n;
        ordonnance = new HashSet<String>();
    }

    public String getNom() {
        return nom;
    }

    public boolean ordonnanceVide() {
        return ordonnance.isEmpty();
    }

    public void ajoutMedicament(String m) {
        ordonnance.add(m);
    }

    public void affiche() {
        System.out.println("Patient : " + nom);
        System.out.println("Ordonnance : " + ordonnance);
    }

    public boolean contientMedicament(String m) {
        return ordonnance.contains(m);
    }

    public void trieOrdonnance() {
        Set<String> ordtrier = new TreeSet<String>(ordonnance);
        ordonnance = ordtrier;
    }
}