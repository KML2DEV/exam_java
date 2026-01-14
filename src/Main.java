import examen.dao.pkg2025.*;

public class Main {
    public static void main(String[] args) {
        SingletonArchive archive = SingletonArchive.getInstance();

        //  allergie arachide
        Client c1 = new Client.Builder("Alice")
                .allergies(EAllergene.ARACHIDE).solde(50).build();
        Plat p1 = Plat.Builder.create("Burger")
                .allergene(EAllergene.ARACHIDE).prix(15).build();
        Commande cmd1 = new Commande(c1);
        cmd1.ajouterPlat(p1);
        Restaurant r = new Restaurant();
        r.traiterCommande(cmd1);
        System.out.println("test allergie: " + c1.getMaCommande());

        //  2 solde negatif
        Client c2 = new Client.Builder("Bob").solde(5).build();
        Plat p2 = Plat.Builder.create("Pizza").prix(20).build();
        Commande cmd2 = new Commande(c2);
        cmd2.ajouterPlat(p2);
        r.traiterCommande(cmd2);
        System.out.println("test solde: " + c2.getMaCommande());

        // test 3
        Client c3 = new Client.Builder("Charlie").solde(100).build();
        Plat p3 = Plat.Builder.create("Salade").prix(10).build();
        Commande cmd3 = new Client(c3);
        cmd3.ajouterPlat(p3);
        r.traiterCommande(cmd3);
        System.out.println("test ok: " + c3.getMaCommande());

        System.out.println("archive:");
        for(String ligne : archive.getArchives()) {
            System.out.println(ligne);
        }
    }
}
