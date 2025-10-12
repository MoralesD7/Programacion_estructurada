package P_estructurada_leetcode;

import java.util.Scanner;

//conversion de un numero real a binario y viceversa podemos implementar los metodos static pero que hueva
public class N_10 {

    public static void main(String[] args) {
        //declaracion de variables

        int decimal , opcion , dividendo, longitud_bin ;
        double s_decimal = 0;
        Scanner sc = new Scanner(System.in);
        String numero_binario = ""  ;
        do {
            System.out.print("Digita una opcion del menu"+"\n"+"1.Convertir de decimal a binario"+
                    "\n"+"2.Convertir de binario a decimal"+"\n"+"3.salir "+"\nopcion:"
            );
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Digita el numero decimal :");
                    decimal = sc.nextInt();
                    dividendo = decimal;
                    do {
                        numero_binario = numero_binario.concat(Integer.toString(dividendo % 2));
                        dividendo = dividendo / 2 ;
                    }while (dividendo != 0);
                    StringBuilder sb = new StringBuilder(numero_binario);
                    System.out.println("el numero decimal convertido a binario es :"+ sb.reverse() );
                    break;
                case 2:
                    sc.nextLine();
                    System.out.println("Digita del numero en binario :");
                    numero_binario = sc.nextLine();
                    longitud_bin = numero_binario.length();

                    int [] caracteres = new int [longitud_bin];

                    for (int j = 0; j < longitud_bin ; j++) {
                        caracteres[j] = Character.getNumericValue(numero_binario.charAt(j));
                    }

                    for (int i = longitud_bin-1,j = 0; i >= 0 ; i--,j++) {
                        if(caracteres[j] ==  1){
                            s_decimal += Math.pow(2,i);
                        }
                    }
                    System.out.println("el numero pasado a decimal es :"+ s_decimal);
                    break;
            }
        }while (opcion!=3);
    }
}
