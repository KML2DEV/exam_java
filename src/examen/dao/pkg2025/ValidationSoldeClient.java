package examen.dao.pkg2025;

public class ValidationSoldeClient implements IValidationHandler {
    private IValidationHandler nextHandler;

    @Override
    public boolean handleValidation(Commande commande, Client client) {
        if (commande == null || client == null) {
            return false;
        }

        double total = commande.getTotal();
        if (client.getSolde() < total) {
            return false;
        }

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
