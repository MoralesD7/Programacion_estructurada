package Ats_logic.recursividad;

import java.util.Scanner;

public class ej_1 {
    // Función recursiva para contar cifras
    public void  aumento (int numero_arranque,int numero_final) {
        if(numero_arranque<=numero_final){
            System.out.print(numero_arranque+"");
            aumento(numero_arranque+1,numero_final);
        }
    }

    public static void main(String[] args) {
        int numero_arranque,numero_final ;
        Scanner sc = new Scanner(System.in);

        System.out.print("Digita el número de arranque y el numero donde termina : ");
        numero_arranque  = sc.nextInt();
        numero_final = sc.nextInt();
        ej_1 obj = new ej_1();
        obj.aumento(numero_arranque,numero_final);



    }
}
