package es3;

import java.util.HashMap;
import java.util.Map;

public class Rubrica {
    private HashMap<String, Number> contatti = new HashMap<>();

    public Rubrica() {
        contatti = new HashMap<>();
    }

    //1-aggiungi contatto
    public void aggiungiContatto(String nome, Number numero) {
        contatti.put(nome, numero);

    }

    //2-cancella tramite nome
    public void rimuoviContatto(String nome) {
        if (contatti.containsKey(nome)) {
            contatti.remove(nome);
            System.out.println("Contatto " + nome + " rimosso.");

        } else {
            System.out.println("Contatto non trovato.");
        }
    }

    //3-Ricerca tramite numero
    public String cercaNome(Number numero) {
        for (Map.Entry<String, Number> entry : contatti.entrySet()) {
            if (entry.getValue().equals(numero)) {
                return entry.getKey();
            }
        }
        return null;
    }

    //4-Ricerca numero tramite nome
    public Number cercaNumero(String nome) {
        return contatti.get(nome);
    }

    //5-Stampa tutti i contatti
    public void stampaContatti() {
        System.out.println("Rubrica: ");
        for (Map.Entry<String, Number> entry : contatti.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
