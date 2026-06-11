import java.util.ArrayList;

public class Media {

    Avis avis;
    PlayListe playListe;
    Utilisateur utilisateur;
    private String titre;
    private int duree;
    private String realisateur;
    private String genre;
    private double scoreMoyen;
    private String annee;
    private String cheminImage;
    private ArrayList<Integer> notes = new ArrayList<>();

    // Constructeur vide
    public Media() {
    }

    // Constructeur avec Titre uniquement (pour AvisTest)
    public Media(String titre) {
        this.titre = titre;
        this.scoreMoyen = 0.0;
    }
	
    public Media(String titre, int duree, String realisateur, String genre, String annee) {
        this.titre = titre;
        this.duree = duree;
        this.realisateur = realisateur;
        this.genre = genre;
        this.scoreMoyen = 0.0; 
        this.annee = annee;
    }

    public void calculerScoreMoyen() {
        if (notes.isEmpty()) {
            this.scoreMoyen = 0.0;
            return;
        }
        double somme = 0;
        for (int note : notes) {
            somme += note;
        }
        this.scoreMoyen = somme / notes.size();
    }

    public void ajouterNote(int note) {
        if (note >= 1 && note <= 5) {
            this.notes.add(note);
            calculerScoreMoyen();
        }
    }

    // getters et setters
    public String getTitre() {
        return titre;
    }

    public int getDuree() {
        return duree;
    }

    public String getRealisateur() {
        return realisateur;
    }

    public String getGenre() {
        return genre;
    }

    public double getScoreMoyen() {
        return scoreMoyen;
    }

    public String getAnnee() {
        return annee;
    }

    public String getCheminImage() {
        return cheminImage;
    }

    public void setCheminImage(String cheminImage) {
        this.cheminImage = cheminImage;
    }
}