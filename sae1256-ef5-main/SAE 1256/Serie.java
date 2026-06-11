import java.util.*;

public class Serie extends Media {

	Collection<Episode> episodes;
	private String nombreEpisodes;
	private int nbEpisodes;

	public Serie() {
	}
		
	public Serie(String titre, String realisateur, String genre, int annee, int duree, int nbEpisodes,String nombreEpisodes) {
	    super(); 
	    this.nbEpisodes = nbEpisodes;
	    this.nombreEpisodes = nombreEpisodes;
	    this.episodes = new ArrayList<Episode>(); 
	}

	public void ajouterEpisode(Episode ep) {
	    this.episodes.add(ep);
	}
	
	public ArrayList<Episode> getEpisodes() {
        return episodes;
    }

}
