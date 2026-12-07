package esdic07;

import java.util.ArrayList;
import java.util.Scanner;

public class GestioneNomi {
	
    public ArrayList<String> nomi = new ArrayList<>();

    public void inserisciNomi() {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        System.out.println("Inserisci i nomi (digita stop per terminare):");

        while (true) {
            input = scanner.nextLine();

            if (input.equalsIgnoreCase("stop")) {
                break;
            }

            nomi.add(input);
        }
    }

    public void stampaNomi() {
        System.out.println("\nNomi memorizzati nella lista:");
        for (String nome : nomi) {
            System.out.println("- " + nome);
        }
    }
}
