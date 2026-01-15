/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pila;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author steph
 */
public class Pila {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        int array[] = new int[10];
        Arrays.fill(array, -1);
        int opc;

        do {

            opc = menu();
            switch (opc) {
                case 1:
                    apilar(array);
                    break;

                case 2:
                    desapilar(array);
                    break;

                case 3:
                    mostrarPrimero(array);
                    break;

                case 4:
                    mostrarUltimo(array);
                    break;
            }
        } while (opc != 0);

    }

    public static int menu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("0. Salir");
        System.out.println("1. Apilar");
        System.out.println("2. Desapilar");
        System.out.println("3. Mostrar Primero");
        System.out.println("4. Mostrar Ultimo");
        int opc = scanner.nextInt();
        return opc;

    }

    public static void apilar(int[] array) {
        Scanner scanner = new Scanner(System.in);
        boolean apilar = false;
        //recorre todo el array
        for (int i = 0; i < array.length; i++) {
            //busca si hay un -1. en caso de encontrarlo se le pide al usuario que introduzca un numero
            if (array[i] == -1) {

                System.out.println();
                System.out.println("Introduce un numero");
                array[i] = scanner.nextInt();

                System.out.println();
                apilar = true;

                //imprme todo el array
                for (int j : array) {
                    System.out.println(j);
                }
                break;
            }
        }

        //si no es el caso, no hay ningun -1, imprime que el array esta lleno
        if (!apilar) {
            System.out.println("\nPILA PLENA");
        }
    }

    public static void desapilar(int[] array) {
        boolean desapilar = false;
        //recorre el array
        for (int i = array.length - 1; i >= 0; i--) {
            //si hay un numero que no sea -1, lo sustituye
            if (array[i] != -1) {
                array[i] = -1;
                desapilar = true;

                //imprime todo el array
                for (int j : array) {
                    System.out.println(j);
                }
                break;
            }
        }

        //si todos son -1, la pila esta vacia
        if (!desapilar) {
            System.out.println("PILA BUIDA");
        }

    }

    public static void mostrarPrimero(int[] array) {
        boolean primero = false;
        //el ultimo ingresado
        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i] != -1) {
                System.out.println(array[i]);
                primero = true;
                break;
            }
        }

        if (!primero) {
            System.out.println("Pila buida");
        }

    }

    public static void mostrarUltimo(int[] array) {
        boolean ultimo = false;
        for (int i = 0; i < array.length; i++) {
            if (array[0] != -1) {
                System.out.println(array[0]);
                ultimo = true;
                break;
            }
        }
        if (!ultimo) {
            System.out.println("Pila buida");
        }
    }

    
}
