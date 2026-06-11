public class Episode extends Media {
    private Serie serie;
    private int saison;
    private int numero;

    public Episode(String titre, int annee, int duree, String realisateur, String genre, int saison, int numero) {
        super(titre, annee, duree, realisateur, genre);
        this.saison = saison;
        this.numero = numero;
    }

    public Serie getSerie() {
        return serie;
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    public int getSaison() {
        return saison;
    }

    public int getNumero() {
        return numero;
    }
}


public class EpisodeTest {

    private Episode episode;

    public void setUp() {
        // Initialisation d'un épisode avant chaque test
        // Paramètres : Titre, Année, Durée, Réalisateur, Genre, Saison, Numéro
        episode = new Episode("L'Hiver vient", 2011, 62, "Tim Van Patten", "Fantasy", 1, 1);
    }

    @Test 1
    public void testConstructeurEtGettersSpecifiques() {
        // Vérification que les attributs propres à la classe Episode sont bien initialisés
        assertEquals(1, episode.getSaison(), "La saison devrait être 1");
        assertEquals(1, episode.getNumero(), "Le numéro de l'épisode devrait être 1");
        
        // Par défaut, la série n'est pas passée dans le constructeur, elle doit donc être nulle
        assertNull(episode.getSerie(), "La série doit être nulle à l'initialisation");
    }

    @Test 2
    public void testConstructeurHeritageMedia() {
        // Vérification des attributs hérités de la classe parente Media
        // (En supposant que Media possède ces getters)
        assertEquals("L'Hiver vient", episode.getTitre(), "Le titre ne correspond pas");
        assertEquals(2011, episode.getAnnee(), "L'année ne correspond pas");
        assertEquals(62, episode.getDuree(), "La durée ne correspond pas");
        assertEquals("Tim Van Patten", episode.getRealisateur(), "Le réalisateur ne correspond pas");
        assertEquals("Fantasy", episode.getGenre(), "Le genre ne correspond pas");
    }

    @Test 3
    public void testSetEtGetSerie() {
        // Création d'une série factice pour le test
        // (Les paramètres dépendent du constructeur de votre classe Serie)
        Serie maSerie = new Serie("Game of Thrones", "David Benioff", "Fantasy", 2011, 60, 73, "73");

        // Exécution : on affecte la série à l'épisode
        episode.setSerie(maSerie);

        // Vérification : l'épisode doit maintenant retourner la bonne série
        assertNotNull(episode.getSerie(), "La série ne devrait plus être nulle");
        assertEquals(maSerie, episode.getSerie(), "L'épisode doit être lié à la série 'Game of Thrones'");
        assertEquals("Game of Thrones", episode.getSerie().getTitre(), "Le titre de la série liée doit correspondre"); // Si Serie a un getTitre()
    }
}