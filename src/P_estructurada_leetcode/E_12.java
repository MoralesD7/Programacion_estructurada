package P_estructurada_leetcode;

import java.util.Scanner;

/*Write a Java program to create the concatenation of the two strings except removing the first character of each string. The length of the strings must be 1 and above.
Test Data: Str1 = Python
Str2 = Tutorial
Sample Output:

ythonutorial*/
public class E_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String First_string  ;
        String Second_string ;

        System.out.println("Digita dos cadenas respectivamente ");
        System.out.print("Cadena 1 :");
        First_string = sc.nextLine();
        System.out.print("Cadena 2 :");
        Second_string = sc.nextLine();

        //tengo de dos o muestro las cadenas juntas o las guardo en variables distintas y las imprimo
        for(int i = 0  ; i<First_string.length()-1;i++){
            System.out.print(First_string.charAt(i+1));
        }
        for(int i = 0  ; i<Second_string.length()-1;i++){
            System.out.print(Second_string.charAt(i+1));
        }
        //alparecer podias hacerlo directamente con el metodo subtring
        /*if (firstString.length() < 1 || secondString.length() < 1) {
            System.out.println("Ambas cadenas deben tener al menos un carácter.");
        } else {
            // Eliminar el primer carácter de cada string y concatenar
            String result = firstString.substring(1) + secondString.substring(1);
            System.out.println("Resultado: " + result);
        }*/

    }
}
