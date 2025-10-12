package Ats_logic.recursividad;
//contar los digitos de un numero el punto de esto es no usar bucles


import java.util.Scanner;

public class ej_3 {
    static int contador = 0 ;
        public static int Contador(int numero) {
            if (numero == 0) {
                return 1;
            }else{
                // Paso 1: Reducimos el número eliminando el último dígito
                int numeroReducido = numero / 10;
                contador++;
                Contador(numeroReducido);
                // Paso 4: Retornamos el resultado final
                return contador;
            }
        }

    public static void main(String[] args) {
        //que tengo que hacer mmmm
        int numero ;

        Scanner sc = new Scanner(System.in);
        System.out.println("digita el numero para contar  la cantidad de digitos que tiene:");
        numero = sc.nextInt();

        System.out.println("La cantidad de digitos que tiene tu numero es : "+Contador(numero));
    }
}
