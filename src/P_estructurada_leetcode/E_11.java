package P_estructurada_leetcode;
//encontrar el elemento de un arraylist
import java.util.ArrayList;
import java.util.Scanner;

public class E_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);
        for(Integer elemento : lista){
            System.out.println(elemento);
        }
        System.out.println("Digita un elemento para buscar en el arraylist :");
        int dato = sc.nextInt();

        for(Integer elemento : lista){
            if(elemento== dato){
                System.out.println("el elemento encontrado fue :"+elemento);
            }
        }
    }
}
