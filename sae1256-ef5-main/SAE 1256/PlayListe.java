import java.util.ArrayList;

public class PlayListe {
    private String nom;
    private String dateCreation;
    private ArrayList<Media> medias;

    public PlayListe(String nom, String dateCreation) {
        this.nom = nom;
        this.dateCreation = dateCreation;
        this.medias = new ArrayList<>();
    }

    public void ajouterMedia(Media m) { 
        medias.add(m); 
    }
    
    public ArrayList<Media> getMedias() { 
        return medias; 
    }
}
