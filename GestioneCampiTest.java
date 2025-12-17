package classietest;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

/**
 * Classe di test per la classe GestioneCampi,per
 * i metodi di aggiunta e rimozione dei campi.
 */
public class GestioneCampiTest {

    // Oggetto da testare
	private GestioneCampi gestioneCampi;

    // Oggetti di tipo Campo usati nei test
    private Campo campo1;
    private Campo campo2;
	
    /**
     * Metodo eseguito prima di ogni test (@Test).
     * Inizializza gli oggetti necessari per garantire
     * che ogni test parta da uno stato pulito.
     */
	@Before
    public void setUp() {
        gestioneCampi = new GestioneCampi();
        campo1 = new Campo("calcio", 1, 50.0, false);
        campo2 = new Campo("tennis", 1, 50.0, false);
    }

    /**
     * Test che verifica l'aggiunta corretta di un campo.
     * Controlla che:
     * - la dimensione della lista sia 1
     * - il campo aggiunto sia effettivamente presente
     */
    @Test
    public void testAggiungiCampo() {
        gestioneCampi.AggiungiCampo(campo1);

        assertEquals(1, gestioneCampi.campi.size());
        assertTrue(gestioneCampi.campi.contains(campo1));
    }

    /**
     * Test che verifica il comportamento in caso di aggiunta
     * di un campo duplicato.
     * È attesa una IllegalStateException.
     */
    @Test(expected = IllegalStateException.class)
    public void testAggiungiCampoDuplicato() {
        gestioneCampi.AggiungiCampo(campo1);
        gestioneCampi.AggiungiCampo(campo1); // duplicato
    }

    /**
     * Test che verifica la rimozione corretta di un campo.
     * Controlla che:
     * - la lista sia vuota dopo la rimozione
     * - il campo non sia più presente
     */
    @Test
    public void testRimuoviCampo() {
        gestioneCampi.AggiungiCampo(campo1);
        gestioneCampi.RimuoviCampo(campo1);

        assertEquals(0, gestioneCampi.campi.size());
        assertFalse(gestioneCampi.campi.contains(campo1));
    }

    /**
     * Test che verifica il comportamento in caso di rimozione
     * di un campo non presente nella lista.
     * È attesa una IllegalStateException.
     */
    @Test(expected = IllegalStateException.class)
    public void testRimuoviCampoNonPresente() {
        gestioneCampi.RimuoviCampo(campo2);
    }
}
