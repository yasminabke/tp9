package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MultiPlayerGameTest {
    private PartieMultiJoueurs partie;

    @BeforeEach
	public void setUp() {
		partie = new PartieMultiJoueurs();
	}

    @Test
    void testDemarrage() {
        String[] noms = {"Pierre", "Paul"};

        assertEquals(
            "Prochain tir : joueur Pierre, tour n° 1, boule n° 1",
            partie.demarreNouvellePartie(noms)
        );
    }

    @Test
    void testEnregistrerLancer() {
        partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});

        assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 2",
            partie.enregistreLancer(5));

        assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1",
            partie.enregistreLancer(3));
    }

    @Test
    void testStrike() {
        partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});

        partie.enregistreLancer(5); // Pierre 1ère boule
        partie.enregistreLancer(3); // Paul 1ère boule

        // STRIKE pour Pierre
        assertEquals(
            "Prochain tir : joueur Pierre, tour n° 2, boule n° 1",
            partie.enregistreLancer(10)
        );
    }


    @Test
	public void testScorePour() {
		partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});
		partie.enregistreLancer(5);
		partie.enregistreLancer(3);
		partie.enregistreLancer(10);
		partie.enregistreLancer(7);
		partie.enregistreLancer(3);
		assertEquals(18, partie.scorePour("Pierre"));
		assertEquals(10, partie.scorePour("Paul"));
	}

    @Test
    void testScoreJoueurInconnu() {
        partie.demarreNouvellePartie(new String[]{"Pierre"});

        assertThrows(IllegalArgumentException.class, () -> {
            partie.scorePour("Jacques");
        });
    }

    @Test
    void testLancerSansDemarrer() {
        PartieMultiJoueurs partie = new PartieMultiJoueurs();

        assertThrows(IllegalStateException.class, () -> {
            partie.enregistreLancer(5);
        });
    }

    @Test
    void testPartieTerminee() {
        partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});

        for (int i = 0; i < 10; i++) {
            partie.enregistreLancer(0);
            partie.enregistreLancer(0);
            partie.enregistreLancer(0);
            partie.enregistreLancer(0);
        }

        assertTrue(partie.estTerminee());
    }

    // ou tout directement dans textExempleComplet
    @Test
    void testExempleComplet() {
        String[] joueurs = {"Pierre", "Paul"};
        partie.demarreNouvellePartie(joueurs);

        // 1er lancer : Pierre 5
        assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 2",
            partie.enregistreLancer(5));

        // 2ème lancer : Pierre 3
        assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1",
            partie.enregistreLancer(3));

        // 3ème lancer : Paul 10 (strike)
        assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 1",
            partie.enregistreLancer(10));

        // 4ème lancer : Pierre 7
        assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 2",
            partie.enregistreLancer(7));

        // 5ème lancer : Pierre 3
        assertEquals("Prochain tir : joueur Paul, tour n° 2, boule n° 1",
            partie.enregistreLancer(3));

        // Vérification des scores
        assertEquals(18, partie.scorePour("Pierre"));
        assertEquals(10, partie.scorePour("Paul"));

        // Vérification joueur inconnu
        assertThrows(IllegalArgumentException.class, () -> {
            partie.scorePour("Jacques");
        });
}

}
