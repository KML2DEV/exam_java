package examen.dao.pkg2025;

public interface IValidationHandler {
    boolean handleValidation(Commande commande, Client client);
    void setNextHandler(IValidationHandler next);
}
