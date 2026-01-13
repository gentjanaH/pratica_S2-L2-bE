package es2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Main {
    public static void main(String[] args) {


        ArrayList<Integer> listaCasuale = generaNumeriCasuali(10);
        System.out.println("Lista casuale ordinata: " + listaCasuale);

        ArrayList<Integer> listaSpecchio = listaOrdineInverso(listaCasuale);
        System.out.println("Lista a specchio: " + listaSpecchio);
    }

    //prima funzione
    public static ArrayList<Integer> generaNumeriCasuali(int n) {
        ArrayList<Integer> listaNumeri = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            listaNumeri.add(random.nextInt(100));
        }
        Collections.sort(listaNumeri);
        return listaNumeri;
    }

    //seconda funzione
    public static ArrayList<Integer> listaOrdineInverso(ArrayList<Integer> primaLista) {
        ArrayList<Integer> listaA = new ArrayList<>(primaLista);
        ArrayList<Integer> listaB = new ArrayList<>(primaLista);
        Collections.reverse(listaB);
        listaA.addAll(listaB);
        return listaA;
    }

//    //terza funzione
//    public static ArrayList<Integer> pariDispari(ArrayList<Integer>)
}
