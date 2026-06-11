import java.util.ArrayList;

public class FactoryMedias {
	public static ArrayList<Media> catalogue = new ArrayList<>();


public static void initDonnees() {
	Film f1 = new Film("Mean Girls", 97, "Mark Waters", "Comédie",3, 2004);
    f1.ajouterNote(5);
    
    Film f2 = new Film("Le Diable s'habille en Prada", 109, "David Frankel", "Drame",3, 2006);
    f2.ajouterNote(4);

    // SERIE : Titre, Durée, Réalisateur, Genre, Année, NbEpisodes
    Serie s1 = new Serie("Gossip Girl", "Josh Schwartz", "Teen Drama", 2007, 121, 300, "300");
    
    // EPISODE : Saison, Numéro, Durée
    Episode ep1 = new Episode(1, 1, 42); 
    s1.ajouterEpisode(ep1);

    catalogue.add(f1);
    catalogue.add(f2);
    catalogue.add(s1);
    
    System.out.println(">> Catalogue 2000s prêt !");
}
}