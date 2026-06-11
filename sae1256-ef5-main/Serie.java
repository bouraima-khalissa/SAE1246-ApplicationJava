import java.util.ArrayList;

public class Serie extends Media {
    private ArrayList<Episode> episodes;
    private String nombreEpisodes;

    public Serie(String titre, int duree, String realisateur, String genre, String annee, String nombreEpisodes) {
        super(titre, duree, realisateur, genre, annee);
        this.nombreEpisodes = nombreEpisodes;
        this.episodes = new ArrayList<>();
    }

    public void ajouterEpisode(Episode e) {
        episodes.add(e);
        e.setSerie(this);
    }

    public ArrayList<Episode> getEpisodes() {
        return episodes;
    }
    
    // getters et setters
    public String getNombreEpisodes() {
        return nombreEpisodes;
    }
}
