package classietest;

import java.util.ArrayList;

public class GestioneCampi {
	
	public ArrayList<Campo> campi = new ArrayList<>();
	
    public void AggiungiCampo(Campo campo) {
        // Controlla se il campo è già presente nella lista
    	if (campi.contains(campo)) {
            // Se è già presente, solleva un'eccezione
    		throw new IllegalStateException();
    	}
        // Aggiunge il campo alla lista
        campi.add(campo);
    }

    public void RimuoviCampo(Campo campo) {
        // Controlla se il campo non è presente nella lista
        if (!campi.contains(campo)) {
            // Se non è presente, solleva un'eccezione
        	throw new IllegalStateException();
        }
        // Rimuove il campo dalla lista
        campi.remove(campo);
    }
}
