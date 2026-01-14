package examen.dao.pkg2025;

import java.util.List;
import java.util.ArrayList;

public class Commande {

    private Client client;
    private List<Plat> plats = new ArrayList<>();

    public Commande(Client client) {
        this.client = client;
    }

    public Client getClient() {
        return client;
    }

    public List<Plat> getPlats() {
        return plats;
    }

    public void ajouterPlat(Plat plat) {
        if (plat != null) {
            plats.add(plat);
        }
    }

    public double getTotal() {
        double total = 0.0;
        for (Plat p : plats) {
            total += p.getPrix();
        }
        return total;
    }
}
