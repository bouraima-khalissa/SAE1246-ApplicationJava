import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class SerieTest {

    @Test
    public void testConstructeurEtGetters() {
        Serie serie = new Serie("Breaking Bad", 45, "Vince Gilligan", "Drame", "2008", "62");

        assertEquals("62", serie.getNombreEpisodes());
        assertNotNull(serie.getEpisodes());
        assertTrue(serie.getEpisodes().isEmpty());
    }

    @Test
    public void testAjouterEpisode() {
        Serie serie = new Serie("Test Serie", 40, "Real", "Genre", "2020", "10");
        Episode ep = new Episode("Episode 1", 40);

        serie.ajouterEpisode(ep);

        assertEquals(1, serie.getEpisodes().size());
        assertTrue(serie.getEpisodes().contains(ep));

        assertEquals(serie, ep.getSerie());
    }

    @Test
    public void testAjouterPlusieursEpisodes() {
        Serie serie = new Serie("Test Serie", 40, "Real", "Genre", "2020", "10");

        Episode ep1 = new Episode("Episode 1", 40);
        Episode ep2 = new Episode("Episode 2", 42);

        serie.ajouterEpisode(ep1);
        serie.ajouterEpisode(ep2);

        assertEquals(2, serie.getEpisodes().size());
    }

    @Test
    public void testListeEpisodesNonNull() {
        Serie serie = new Serie("Test Serie", 40, "Real", "Genre", "2020", "10");

        assertNotNull(serie.getEpisodes());
    }
}