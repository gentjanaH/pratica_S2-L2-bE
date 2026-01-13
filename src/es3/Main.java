package es3;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        HashMap<String, Number> contatti = new HashMap<>();

        //contatti di prova
        contatti.put("Mario", 123456);
        contatti.put("Sara", 546338);
        contatti.put("Marta", 8453839);
        contatti.put("Lucia", 8464839);
        contatti.put("Antonio", 8464538);

        System.out.println("Tutti i contatti: " + contatti);
        //inserisco contatti


        System.out.println("AGGIUNGI UN NUOVO CONTATTO");
        System.out.println("Nome: ");
        String nomeContatto = scanner.nextLine();
        System.out.println("Numero di telefono: ");
        int numeroTelefono = scanner.nextInt();
        scanner.nextLine();
        contatti.put(nomeContatto, numeroTelefono);
        System.out.println("Contatti Aggiornati: " + contatti);

        //cancello contatti
        System.out.println("Per eliminare un contatto inserisci il nome, premi Z per annullare.");
        String eliminaContatto = scanner.nextLine();
        if (eliminaContatto.contains("Z")) System.out.println("operazione annullata");
        else
            System.out.println("Ho rimosso " + eliminaContatto + " " + contatti.remove(eliminaContatto) + " dai contatti. ");
        System.out.println("Contatti Aggiornati: " + contatti);

        //ricerca tramite un numero di telefono
        System.out.println("Quale numero desideri cercare?");
        Number numeroDaCercare = scanner.nextInt();
        scanner.nextLine();
        String nomeTrovato = null;

        for (String nome : contatti.keySet()) {
            if (contatti.get(nome).equals(numeroDaCercare)) {
                nomeTrovato = nome;
                break;
            }


        }
        if (nomeTrovato != null) {
            System.out.println("Il numero " + numeroDaCercare + " appartiene a: " + nomeTrovato);
        } else {
            System.out.println("Numero non trovato.");
        }
        System.out.println("Elenco dei valori: " + contatti.values());

        //Ricerca numero di telefono tramite il nome
        System.out.println("Chi vuoi cercare?");
        String nomeCercato = scanner.nextLine();
        if (contatti.containsKey(nomeCercato))
            System.out.println("Numero di: " + nomeCercato + " " + contatti.get(nomeCercato));
        else System.out.println("Contatto non presente in rubrica");

        System.out.println("Numero di Lucia: " + contatti.get("Lucia"));

        //Stampa di tutti i contatti
        System.out.println("Tutti i contatti: " + contatti);
    }
}
