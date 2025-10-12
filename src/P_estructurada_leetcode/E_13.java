package P_estructurada_leetcode;

import java.util.Scanner;

/*
Write a Java program to create a string taking the first three characters from a given string. If the string length is less than 3 use "#" as substitute characters.
Test Data: Str1 = " "
Sample Output:

###*/
public class E_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String First_string  ;
        String replace ;
        System.out.println("Digita dos cadenas respectivamente ");
        System.out.print("Cadena 1 :");
        First_string = sc.nextLine();

        if(First_string.length()<3){
            replace = First_string;
            while (replace.length()< 3){
                replace = replace.concat("#");
            }
            System.out.println(replace);
        }else{
            System.out.println("no entre al bucle ");

            System.out.println("tu cadena es :"+First_string);
        }
    }
}
