import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AvisTest {

    private Media media;
    private Avis avis;

    @BeforeEach
    public void setUp() {
        media = new Media("Film Test");
        avis = new Avis(media, 5, "Très bon film");
    }

    @Test
    public void testConstructeurEtGetters() {
        assertEquals(media, avis.getMedia());
        assertEquals(5, avis.getNote());
        assertEquals("Très bon film", avis.getCommentaire());
    }

    @Test
    public void testNoteMin() {
        Avis avisMin = new Avis(media, 0, "Très mauvais");
        assertEquals(0, avisMin.getNote());
    }

    @Test
    public void testNoteMax() {
        Avis avisMax = new Avis(media, 10, "Excellent");
        assertEquals(10, avisMax.getNote());
    }

    @Test
    public void testNoteNegative() {
        Avis avisNegatif = new Avis(media, -1, "Invalide ?");
        assertEquals(-1, avisNegatif.getNote()); 
    }

    @Test
    public void testCommentaireVide() {
        Avis avisVide = new Avis(media, 3, "");
        assertEquals("", avisVide.getCommentaire());
    }

    @Test
    public void testCommentaireNull() {
        Avis avisNull = new Avis(media, 3, null);
        assertNull(avisNull.getCommentaire());
    }

    @Test
    public void testMediaNonNull() {
        assertNotNull(avis.getMedia());
    }

    @Test
    public void testMediaCorrect() {
        Media autreMedia = new Media("Série Test");
        Avis autreAvis = new Avis(autreMedia, 4, "Bien");
        assertEquals(autreMedia, autreAvis.getMedia());
        assertNotEquals(media, autreAvis.getMedia()); 
    }

    @Test
    public void testSetNote() {
        avis.setNote(2);
        assertEquals(2, avis.getNote());
    }

    @Test
    public void testSetCommentaire() {
        avis.setCommentaire("Pas mal");
        assertEquals("Pas mal", avis.getCommentaire());
    }
}