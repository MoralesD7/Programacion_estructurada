package P_estructurada_leetcode;

import java.util.HashMap;

public class Ransomnote {
    static boolean construct (String ransom,String magazine){
        //algortimo de complejidad B(n+m)
        HashMap<Character , Integer> almacen = new HashMap<>();
        int acumulador = 0 ;

        for (int i = 0; i < magazine.length(); i++) {
            char caracter = magazine.charAt(i);//tengo que almacenar el magazine (herramientas e iteraciones)
            if (!almacen.containsKey(caracter)){
                acumulador = 1 ;
                almacen.put(caracter,acumulador);
            }else {
                acumulador = almacen.get(caracter);
                almacen.replace(caracter,++acumulador);
            }
        }
        for (int i = 0; i < ransom.length(); i++) {
            char caracter = ransom.charAt(i);
            if (almacen.containsKey(caracter) && almacen.get(caracter)>=1){//se encuentra cadena de r y char >=1 then
                acumulador = almacen.get(caracter);
                almacen.replace(caracter,--acumulador);
            }else{
                return false ;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String ransom = "abbb";
        String magazine = "abab";
        if (construct(ransom,magazine)){
            System.out.println("se construyo el ransom de manera adecuada ");
        }else {
            System.out.println("No se pudo construir el ransom");
        }
    }
}
