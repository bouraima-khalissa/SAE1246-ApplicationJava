public class Episode extends Media {

	Serie serie;
	private int saison;
	private int numero;
	private int dureeEpisode;

	public Episode() {
	}
	
	public Episode(Serie serie, int saison, int numero, int dureeEpisode) {
        super();
        this.serie = serie;
        this.saison = saison;
        this.numero = numero;
        this.dureeEpisode = dureeEpisode;
    }

	public int getSaison() {
    return saison;
	}

	public int getNumero() {
    	return numero;
	}

	public int getDureeEpisode() {
 		return dureeEpisode;
	}

}