package examen.dao.pkg2025;

import java.util.Set;
import java.util.HashSet;

public class Client implements IObserver {
    private String nom;
    private double solde;
    private Set<EAllergene> allergies = new HashSet<>();
    private String maCommande = "";

    private Client() {}

    public static class Builder {
        private String nom;
        private double solde = 0.0;
        private Set<EAllergene> allergies = new HashSet<>();

        public Builder(String nom) {
            this.nom = nom;
        }

        public Builder solde(double solde) {
            this.solde = solde;
            return this;
        }

        public Builder allergies(EAllergene allergene) {
            allergies.add(allergene);
            return this;
        }

        public Client build() {
            Client client = new Client();
            client.nom = this.nom;
            client.solde = this.solde;
            client.allergies = this.allergies;
            return client;
        }
    }

    public Set<EAllergene> getAllergies() {
        return allergies;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public String getNom() {
        return nom;
    }

    public String getMaCommande() {
        return maCommande;
    }

    public void setMaCommande(String maCommande) {
        this.maCommande = maCommande;
    }

    public void update(String message) {
        maCommande = message;  // écrasé au lieu d'ajouter
    }

}

