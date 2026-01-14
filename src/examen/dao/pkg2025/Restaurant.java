package examen.dao.pkg2025;

import java.util.ArrayList;
import java.util.List;

public class Restaurant implements ISubject {

    private List<IObserver> observers = new ArrayList<>();
    private IValidationHandler validationChain;

    public Restaurant() {
        // Chaîne de validation : allergènes puis solde
        ValidationAllergene vAllergene = new ValidationAllergene();
        ValidationSoldeClient vSolde = new ValidationSoldeClient();
        vAllergene.setNextHandler(vSolde);
        this.validationChain = vAllergene;
    }

    public void traiterCommande(Commande commande) {
        if (commande == null || commande.getClient() == null) {
            return;
        }

        Client client = commande.getClient();
        boolean valide = validationChain.handleValidation(commande, client);

        if (valide) {
            // Ici on simule la réussite : on met à jour le solde du client
            double total = commande.getTotal();
            client.setSolde(client.getSolde() - total);
            client.setMaCommande("COMMANDE VALIDEE : " + total + "€ pour " + commande.getPlats().size() + " plat(s)");
            notifyObservers("Commande validée pour " + client.getNom());
            SingletonArchive.getInstance().ajouterLigne("OK - " + client.getNom() + " - " + total + "€");
        } else {
            client.setMaCommande("COMMANDE REFUSEE");
            notifyObservers("Commande refusée pour " + client.getNom());
            SingletonArchive.getInstance().ajouterLigne("REFUS - " + client.getNom());
        }
    }

    // Implémentation ISubject
    @Override
    public void addObserver(IObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (IObserver obs : observers) {
            obs.update(message);
        }
    }
}
