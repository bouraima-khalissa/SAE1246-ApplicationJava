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


public class FactoryMediasTest {

    public void setUp() {
        // Nettoyage crucial de la liste statique avant chaque test pour éviter que les tests ne s'influencent entre eux.
        FactoryMedias.catalogue.clear();
    }

    @Test 1
    public void testInitDonnees_AjouteTroisMediasAuCatalogue() {
        // Exécution
        FactoryMedias.initDonnees();

        // Vérification
        assertEquals(3, FactoryMedias.catalogue.size(), "Le catalogue doit contenir exactement 3 éléments après l'initialisation.");
    }

    @Test 2
    public void testInitDonnees_ContenuEtOrdreDesMedias() {
        // Exécution
        FactoryMedias.initDonnees();

        // Vérification de l'élément 1 (Mean Girls)
        Media media1 = FactoryMedias.catalogue.get(0);
        assertTrue(media1 instanceof Film, "Le premier élément devrait être de type Film");
        // On suppose qu'il existe une méthode getTitre() héritée de la classe Media
        assertEquals("Mean Girls", media1.getTitre()); 

        // Vérification de l'élément 2 (Le Diable s'habille en Prada)
        Media media2 = FactoryMedias.catalogue.get(1);
        assertTrue(media2 instanceof Film, "Le deuxième élément devrait être de type Film");
        assertEquals("Le Diable s'habille en Prada", media2.getTitre());

        // Vérification de l'élément 3 (Gossip Girl)
        Media media3 = FactoryMedias.catalogue.get(2);
        assertTrue(media3 instanceof Serie, "Le troisième élément devrait être de type Serie");
        assertEquals("Gossip Girl", media3.getTitre());
    }

    @Test 3
    public void testInitDonnees_SerieContientBienSonEpisode() {
        // Exécution
        FactoryMedias.initDonnees();

        // Récupération de la série (3ème élément)
        Serie s1 = (Serie) FactoryMedias.catalogue.get(2);

        // Vérification
        // On suppose qu'il existe une méthode getEpisodes() dans la classe Serie 
        // qui renvoie une List<Episode> ou que vous avez une méthode getNbEpisodes()
        assertNotNull(s1.getEpisodes(), "La liste des épisodes ne doit pas être nulle");
        assertEquals(1, s1.getEpisodes().size(), "La série devrait contenir exactement 1 épisode après l'initialisation");
    }
}