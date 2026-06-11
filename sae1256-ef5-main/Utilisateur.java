import java.util.ArrayList;

public class Utilisateur {
    private String pseudo;
    private String email;
    private ArrayList<Utilisateur> utilisateursSuivis;
    private ArrayList<Avis> mesAvis;

    //constructeur
    public Utilisateur(String pseudo, String email) {
        this.pseudo = pseudo;
        this.email = email;;
        this.utilisateursSuivis = new ArrayList<>();
        this.mesAvis = new ArrayList<>();
    }

    //méthode pour "Suivre un autre utilisateur" 
    public void suivreUtilisateur(Utilisateur autre) {
        if (autre != null && !this.utilisateursSuivis.contains(autre)) {
            this.utilisateursSuivis.add(autre);
            System.out.println(this.pseudo + " suit maintenant " + autre.pseudo);
        }
    }

    //méthode pour "Ne plus suivre un utilisateur"
    public void unfollow(Utilisateur autre) {
        if (autre != null && this.utilisateursSuivis.contains(autre)) {
            this.utilisateursSuivis.remove(autre);
            System.out.println(this.pseudo + " ne suit plus " + autre.pseudo);
        }
    }

    // Méthode pour "Noter un média" 
    public void noterMedia(Media media, int note, String commentaire) {
        // création de l'avis
        Avis nouvelAvis = new Avis(this, media, note, commentaire);
        
        //ajout à la liste des avis de l'utilisateur
        this.mesAvis.add(nouvelAvis);
        
        //envoi de la note au média pour le mettre à jour
        media.ajouterNote(note); 
    }
    
    // getters et setters
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPseudo() {
	    return this.pseudo;
	}
}