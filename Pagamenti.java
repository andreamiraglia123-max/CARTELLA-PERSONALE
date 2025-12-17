package classietest;

import java.time.*;

/**
 * La classe Pagamenti gestisce le informazioni relative a un pagamento
 * associato a una prenotazione.
 * Si occupa del calcolo dei costi e dell'invio del pagamento.
 */
public class Pagamenti {
	
    // Identificativo univoco del pagamento
	int idPagamento;

    // Prenotazione associata al pagamento
	Prenotazione prenotazione;

    // Importo totale del pagamento
	double importo;

    // Data in cui è stato effettuato il pagamento
	LocalDate dataPagamento;

    // Esito del pagamento (true = successo, false = fallito)
	boolean esito;
	
    /**
     * Costruttore della classe Pagamenti.
     * Inizializza tutti gli attributi del pagamento.
     */
	public Pagamenti(int idPagamento, Prenotazione prenotazione,
                     double importo, LocalDate dataPagamento, boolean esito) {
		this.idPagamento = idPagamento;
		this.prenotazione = prenotazione;
		this.importo = importo;
		this.dataPagamento = dataPagamento;
		this.esito = esito;
	}
	
    /**
     * Calcola il costo base della prenotazione.
     * Il costo totale è dato dal numero di partecipanti
     * moltiplicato per il prezzo a persona del campo scelto.
     */
	public double CalcoloCosto(Prenotazione prenotazione) {
        // Calcolo del costo base
		prenotazione.costoTotale =
                prenotazione.listaPartecipanti.size() *
                prenotazione.campoScelto.prezzoAPersona;
		return prenotazione.costoTotale;
	}
	
    /**
     * Calcola il costo aggiuntivo per eventuali servizi extra.
     * Se è stata richiesta l'attrezzatura, viene aggiunto
     * un costo fisso di 5 euro.
     */
	public double CalcoloCostoAggiuntivo(Prenotazione prenotazione) {
        // Verifica se è stata richiesta l'attrezzatura
		if (prenotazione.attrezzaturaRichiesta == true)
		    prenotazione.costoTotale += 5;
		return prenotazione.costoTotale;	
	}
	
    /**
     * Metodo che si occupa dell'invio del costo al sistema bancario.
     * L'implementazione è lasciata vuota perché dipende
     * da un servizio esterno
     */
	public void InviaCosto() {
	}
}
