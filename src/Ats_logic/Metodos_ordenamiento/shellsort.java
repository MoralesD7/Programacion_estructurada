package Ats_logic.Metodos_ordenamiento;

import java.util.Scanner;

public class shellsort {
    public static void main(String[] args) {
        //deossssssss vamo a hacer shell sort q flojera tengo la verdad
        //consiste en tomo la distancia y zaz la parto como mago suaaaaaaaaa
        //como que ya le agarre la onda skiper dejame ver si si se puede haber que pedooooo

        //declaracion de variables
        boolean desordenado = false;
        int n_valores, v_intercambiado, divisor;

        //Scanner
        Scanner sc = new Scanner(System.in);

        //solicitar numero de elementos del array
        System.out.println("Digita la cantidad de elementos que tiene tu array perrillo:");
        n_valores = sc.nextInt();

        int[] shell = new int[n_valores]; //asignacion de elementos del array

        //ahora si vamos a ver quien es la perra de quien
        //vamos a solicitar los datos
        for (int i = 0; i < n_valores; i++) {
            System.out.println("Digita el elemento " + (i + 1));
            shell[i] = sc.nextInt();
        }
        //ahora si viene la verdadera logica perrillo
            divisor = n_valores / 2; //division para saber con quien se compara
            for (int salto = divisor; salto >= 1; salto /= 2) { //cond real cuando salto disminuya pero siempre llegue a 1
                System.out.println("salto:" + salto);
                boolean repetidor = false;
                for (int i = 0;(i + salto) < n_valores ; i++) { //este for ambos conjuntos tanto en el A como B
                    do{
                        //imprime el arreglo para ver los cambios
                        System.out.println("Arreglo actual:");
                        for (int m = 0; m < shell.length; m++) {
                            System.out.print(shell[m] + " , ");
                        }
                        System.out.println();
                        //se realizan los intercambios de manera correcta en este for
                        for (int j = i; (j + salto) < n_valores; j += salto) {
                            System.out.println("Posicion del primer elemento: " + j);
                            if (shell[j] > shell[j + salto]) {

                                v_intercambiado = shell[j];
                                shell[j] = shell[j + salto];
                                shell[j + salto] = v_intercambiado;
                                repetidor=true;
                                System.out.println("valor 1er_intercambio  : " + shell[j] + " , valor 2do_intercambio: " + shell[j + salto]);
                                System.out.println();
                                System.out.println("array despues del cambio:");
                                for (int m = 0; m < shell.length; m++) {
                                    System.out.print( " "+shell[m]);
                                }
                                System.out.println();
                            } else {
                                System.out.println("iteracion perdida por que no es mayor ");
                                repetidor=false;
                            }
                        }
                    }while(repetidor);
                }
            }


        System.out.println("\nlos elementos del arreglo ya ordenados son:");
        for (int i = 0; i < shell.length; i++) {
            System.out.print(shell[i] + " , ");
        }
    }
}