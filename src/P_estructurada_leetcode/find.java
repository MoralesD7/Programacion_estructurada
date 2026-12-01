package P_estructurada_leetcode;

import java.util.HashMap;
import java.util.HashSet;

public class find {
    //uso de hashset mejorar  B(n)

    public static boolean findmore(int [] array ){
            HashSet<Integer> elementos = new HashSet<>();
        for (int i = 0; i < array.length ; i++) {
            if (elementos.add(array[i])){
                continue;
            }else{
                return true  ;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int [] array ={3,5,2,6,5};
        if (findmore(array)){
            System.out.println("Se hayo un valor repetido mas de una vez ");
        }else {
            System.out.println("No se hayo ningun valor repetido");
        }
    }
}
