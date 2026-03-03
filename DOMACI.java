package DOMACI;

import java.util.Scanner;

public class DOMACI {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Unesi veličinu niza: ");
        int n = sc.nextInt();

        int[] niz = new int[n];

        unosNiza(niz, sc);
        ispisNiza(niz);

        int suma = sumaParnih(niz);

        System.out.println("Suma parnih brojeva je: " + suma);

        sc.close();
    }

    public static void unosNiza(int[] niz, Scanner sc) {
        for (int i = 0; i < niz.length; i++) {
            System.out.print("Element " + i + ": ");
            niz[i] = sc.nextInt();
        }
    }

    public static void ispisNiza(int[] niz) {
        System.out.print("Niz: ");
        for (int broj : niz) {
            System.out.print(broj + " ");
        }
        System.out.println();
    }

    public static int sumaParnih(int[] niz) {
        int suma = 0;
        for (int broj : niz) {
            if (broj % 2 == 0) {
                suma += broj;
            }
        }
        return suma;
    }
}
