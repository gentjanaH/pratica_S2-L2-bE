package es3;

public class Main {
    public static void main(String[] args) {
        Rubrica rubrica = new Rubrica();

        //Aggiunta contatti
        rubrica.aggiungiContatto("Mario", 123445);
        rubrica.aggiungiContatto("Sara", 463828);
        rubrica.aggiungiContatto("Stella", 6322839);
        rubrica.aggiungiContatto("Marta", 6387639);

        rubrica.stampaContatti();

        //Ricerca per nome
        System.out.println("Numero di Marta: " + rubrica.cercaNumero("Marta"));

        //Ricerca per numero
        String nome = rubrica.cercaNome(463828);
        if (nome != null) {
            System.out.println("Il numero inserito appartiene a " + nome);
        }
        //Elimina contatto
        rubrica.rimuoviContatto("Mario");
        rubrica.stampaContatti();
    }
}