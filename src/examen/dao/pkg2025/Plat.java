package examen.dao.pkg2025;

import java.util.List;
import java.util.ArrayList;

public class Plat {
    private String nom;
    private double prix;
    private List<EAllergene> allergenes = new ArrayList<>();

    // Builder statique
    public static class Builder {
        private String nom;
        private double prix = 0.0;
        private List<EAllergene> allergenes = new ArrayList<>();

        public static Builder create(String nom) {
            Builder builder = new Builder();
            builder.nom = nom;
            return builder;
        }

        public Builder allergene(EAllergene allergene) {
            allergenes.add(allergene);
            return this;
        }

        public Builder prix(double prix) {
            this.prix = prix;
            return this;
        }

        public Plat build() {
            Plat plat = new Plat();
            plat.nom = this.nom;
            plat.prix = this.prix;
            plat.allergenes = this.allergenes;
            return plat;
        }
    }

    public double getPrix() {
        return prix;
    }

    public List<EAllergene> getAllergenes() {
        return allergenes;
    }
}
