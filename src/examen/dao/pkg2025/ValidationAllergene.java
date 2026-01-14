package examen.dao.pkg2025;

public class ValidationAllergene implements IValidationHandler {
    private IValidationHandler nextHandler;

    @Override
    public boolean handleValidation(Commande commande, Client client) {
        if (commande == null || client == null) {
            return false;
        }

        for (Plat plat : commande.getPlats()) {
            for (EAllergene allergenePlat : plat.getAllergenes()) {
                if (client.getAllergies().contains(allergenePlat)) {
                    return false;
                }
            }
        }

        // Pas d'allergène -> passe au suivant
        if (nextHandler != null) {
            return nextHandler.handleValidation(commande, client);
        }
        return true;
    }

    @Override
    public void setNextHandler(IValidationHandler next) {
        this.nextHandler = next;
    }
}
