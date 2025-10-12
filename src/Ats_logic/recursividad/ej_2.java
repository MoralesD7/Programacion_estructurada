package Ats_logic.recursividad;

import java.util.Scanner;

//suma iteratica recursividad
public class ej_2 {
    static int valor_partida=0,suma_iterativa = 0;
    // Función recursiva para contar cifras
    public  void suma_iterativa (int numero_limite ) {
        if(numero_limite >= valor_partida){
            System.out.println("------------");
            System.out.println("la suma iterativa lleva "+suma_iterativa);
            suma_iterativa +=numero_limite;
            suma_iterativa(numero_limite-1);
        }
    }
    public static void main(String[] args) {
        int numero_limite  ;
        Scanner sc = new Scanner(System.in);

        System.out.print("Digita el número de arranque y el numero donde termina : ");
        numero_limite  = sc.nextInt();
        ej_2 obj = new ej_2();
        obj.suma_iterativa(numero_limite);
    }

}
