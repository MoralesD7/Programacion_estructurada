package P_estructurada_leetcode;
import java.util.ArrayList;
import java.util.HashMap;

public class Sum {
    //complejidad B(n)
    public static HashMap<Integer,Integer> getvalores (int  [] array,int target){
        HashMap<Integer,Integer> res_indice = new HashMap<>();
        HashMap<Integer,Integer> valores = new HashMap<>();
        int residuo = 0 ;
        for (int i = 0; i < array.length ; i++) {
            residuo = target - array[i];
            if(!res_indice.containsKey(array[i]) ){//si H(array[i]].contains
               res_indice.put(residuo,i);//añade el valor del residuo y la P
            }else {
                valores.put(i,res_indice.get(array[i]));//Guardamos el i_actual y obtenemos Iterador del hash
                return valores;
            }

        }

        return null ;
    }
    public static void main(String[] args) {
//        int [] numeros = {5,9,10,11};
//        int target =14;
//        boolean detener = false;
//        ArrayList <Integer > indices = new ArrayList<>();
//        for (int i = 0;  i <numeros.length  ; i++) {
//            for (int j = 0; j < numeros.length ; j++) {
//                if (i==j ){continue;}
//                if(numeros[i]+numeros[j] == target) {
//                    indices.add(j);
//                    indices.add(i);
//                    detener = true;
//                    break;
//                }
//            }
//            if (detener){
//                break;
//            }
//        }
//        System.out.println("Los indices que conforman al target son "+ indices.toString());
        int [] numeros ={10,5,20,30};
        int target = 15 ;
        System.out.println("Los indices de tu target son :"+getvalores(numeros,target));


    }

}
