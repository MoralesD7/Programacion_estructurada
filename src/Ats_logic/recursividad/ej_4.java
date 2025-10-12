package Ats_logic.recursividad;

import java.util.Scanner;

//factorial
public class ej_4 {
    static int contador = 0,factorial = 1,mult_iterativa= 1;
    public static int Factorial(int limite ){
        if(contador < limite){
            contador++;
            mult_iterativa = factorial* mult_iterativa;
            factorial++;
            Factorial(limite);
        }
        return mult_iterativa;

    }
    public static void main(String[] args) {
        //que tengo que hacer mmmm
        int numero ;

        Scanner sc = new Scanner(System.in);
        System.out.println("digita el limite  para mulltiplicar hasta el factorial:");
        numero = sc.nextInt();

        System.out.println("El factorial dio como resultado : "+Factorial(numero));
    }
}
