package classietest;
import java.util.ArrayList;
import java.time.*;

public class Prenotazione {
	
	int idPrenotazione;
	Campo campoScelto;
	Utente utente;
	LocalDate dataOra;
	ArrayList<String>listaPartecipanti;
	double costoTotale;
	boolean attrezzaturaRichiesta;
	
	public Prenotazione(int idPrenotazione,Campo campoScelto,Utente utente,LocalDate dataOra,ArrayList<String>listaPartecipanti,double costoTotale,boolean attrezzaturaRichiesta) {
		this.idPrenotazione=idPrenotazione;
		this.campoScelto=campoScelto;
		this.utente=utente;
		this.dataOra=dataOra;
		this.listaPartecipanti=listaPartecipanti;
		this.costoTotale=costoTotale;
		this.attrezzaturaRichiesta=attrezzaturaRichiesta;
	}
	
	public void SalvataggioPrenotazione() {
		//qui dovrebbe essere implementata la funzione di salvataggion nel database
	}
	
	
}
