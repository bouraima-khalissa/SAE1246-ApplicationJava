import java.util.ArrayList;

public class TestPlayListe {
    public static void main(String[] args) {
        //  Création de la playlist
        PlayListe maPlaylist = new PlayListe("Favoris", "15/03/2026");

          // 2. Création de deux objets de Media
        Media m1 = new Media("Le Diable s'habille en Prada", 109, "David Frankel", "Drame",3, 2006);
        Media m2 = new Media("Gossip Girl", "Josh Schwartz", "Teen Drama", 2007, 121, 300, "300");

        // 3. Test de l'ajout
        System.out.println("Ajout des médias...");
        maPlaylist.ajouterMedia(m1);
        maPlaylist.ajouterMedia(m2);

        // Vérification du contenu
        ArrayList<Media> listeRecup = maPlaylist.getMedias();
       
        System.out.println("Détails de la Playlist");
        System.out.println("Nombre d'éléments : " + listeRecup.size());

        for (Media m : listeRecuperee) {
            System.out.println("- " + m.toString());
        }

        // Validation
        if (listeRecuperee.size() == 2) {
            System.out.println("Les médias ont été correctement ajoutés.");
        } else {
            System.out.println("Erreur : La taille de la liste est incorrecte.");
        }


    }
}