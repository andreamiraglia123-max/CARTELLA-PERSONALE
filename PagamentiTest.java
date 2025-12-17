package classietest;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Verifica il corretto calcolo del costo base e dei costi aggiuntivi
 * associati a una prenotazione.
 */
public class PagamentiTest {

    // Oggetto Pagamenti da testare
    private Pagamenti pagamento;

    // Oggetti di supporto utilizzati nei test
    private Prenotazione prenotazione;
    private Campo campo;
    private Utente utente;

    /**
     * Metodo eseguito prima di ogni test.
     * Inizializza gli oggetti necessari in modo che
     * ogni test parta da uno stato coerente e indipendente.
     */
    @Before
    public void setUp() {
        // Creazione del campo sportivo
        campo = new Campo("tennis", 1, 10.0, false);

        // Creazione dell'utente che effettua la prenotazione
        utente = new Utente(1, "mariorossi@gmail.com", "1234");

        // Lista dei partecipanti alla prenotazione
        ArrayList<String> partecipanti =
                new ArrayList<>(List.of("Mario", "Andrea", "Alberto", "Mattia"));

        // Creazione della prenotazione
        prenotazione = new Prenotazione(
                1,                  // id prenotazione
                campo,              // campo scelto
                utente,             // utente
                LocalDate.of(2025, 12, 3), // data prenotazione
                partecipanti,       // lista partecipanti
                0,                  // costo totale iniziale
                false               // attrezzatura non richiesta
        );

        // Creazione del pagamento associato alla prenotazione
        pagamento = new Pagamenti(
                1,                  // id pagamento
                prenotazione,       // prenotazione associata
                prenotazione.costoTotale, //costo prenotazione
                LocalDate.now(),    // data del pagamento
                true                // esito positivo
        );
    }

    /**
     * Test del metodo CalcoloCosto().
     * Verifica che il costo venga calcolato correttamente
     * in base al numero di partecipanti e al prezzo del campo.
     */
    @Test
    public void testCalcoloCosto() {
        double costo = pagamento.CalcoloCosto(prenotazione);

        // 4 partecipanti * 10 € = 40 €
        assertEquals(40.0, costo, 0.001);
        assertEquals(40.0, prenotazione.costoTotale, 0.001);
    }

    /**
     * Test del metodo CalcoloCostoAggiuntivo() con attrezzatura richiesta.
     * Verifica che venga aggiunto un costo extra di 5 €.
     */
    @Test
    public void testCalcoloCostoAggiuntivoConAttrezzatura() {
        pagamento.CalcoloCosto(prenotazione);
        prenotazione.attrezzaturaRichiesta = true;

        double costo = pagamento.CalcoloCostoAggiuntivo(prenotazione);

        assertEquals(45.0, costo, 0.001); // costo base + 5 €
    }

    /**
     * Test del metodo CalcoloCostoAggiuntivo() senza attrezzatura richiesta.
     * Verifica che il costo rimanga invariato.
     */
    @Test
    public void testCalcoloCostoAggiuntivoSenzaAttrezzatura() {
        pagamento.CalcoloCosto(prenotazione);
        prenotazione.attrezzaturaRichiesta = false;

        double costo = pagamento.CalcoloCostoAggiuntivo(prenotazione);

        assertEquals(40.0, costo, 0.001);
    }

    /**
     * Test del metodo InviaCosto().
     */
    @Test
    public void testInviaCosto() {
        pagamento.InviaCosto();
    }
}
