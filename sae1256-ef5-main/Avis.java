public class Avis {
    private Utilisateur utilisateur;
    private Media media;
    private int note;
    private String commentaire;

    // constructeur 
    public Avis(Utilisateur utilisateur, Media media, int note, String commentaire) {
        this.utilisateur = utilisateur;
        this.media = media;
        this.note = note;
        this.commentaire = commentaire;
    }

    // getters
    public int getNote() {
        return note;
    }

    public Media getMedia() {
        return media;
    }
}
