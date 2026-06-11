public class TestUtilisateur {
    public static void main(String[] args) {
        //Création des utilisateurs
        Utilisateur User1 = new Utilisateur("User1", "user1@email.com");
        Utilisateur User2 = new Utilisateur("User2", "user2@email.com");

        //Création d'un média pour le test
        Media mediaa = new Media("Mean Girls", 97, "Mark Waters", "Comédie",3, 2004);

        System.out.println("Test Suivre Utilisateur");
        // user1 suit User2
        User1.suivreUtilisateur(User2);

        // Test du doublon
       User1.suivreUtilisateur(User2);

       System.out.println("\n Test Notation Média ");
        // User2 note le film
        User2.noterMedia(mediaa, 5, "TOP !");
        // User1 note aussi le film
        User1.noterMedia(mediaa, 4, "Divertissant");

        System.out.println("\nTests terminés avec succès.");

    }


}