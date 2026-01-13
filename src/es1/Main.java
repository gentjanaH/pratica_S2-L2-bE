package es1;

import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quante parole devi inserire nella lista?");
        int numero = Integer.parseInt(scanner.nextLine());

        HashSet<String> paroleDuplicate = new HashSet<>();
        HashSet<String> paroleInserite = new HashSet<>();

        for (int i = 0; i < numero; i++) {
            System.out.println("Inserisci una parola: ");
            String parola = scanner.nextLine();
            if (paroleInserite.add(parola)) System.out.println("parola aggiunta");

            else paroleDuplicate.add(parola);

        }
        System.out.println("Numero parole distinte: " + paroleInserite.size());
        System.out.println("Lista parole distinte" + paroleInserite);
        System.out.println("Lista parole duplicate" + paroleDuplicate);


    }
}
