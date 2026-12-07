package esdic07;

public class Fibonacci {

    public void mostraSequenza() {

        int primo = 0;
        int secondo = 1;
        int successivo;

        System.out.print(primo + " " + secondo + " ");

        successivo = primo + secondo;

        while (successivo < 100) {

            System.out.print(successivo + " ");

            primo = secondo;
            secondo = successivo;

            successivo = primo + secondo;
        }
    }
}
