package P_estructurada_leetcode;

import java.util.*;

public class Group_anagrams {
    static List<List<String>> group_anagrams (List<String> anagrams){
        List<List<String>> listado = new ArrayList<>();
        HashMap<String,ArrayList<String>> hash = new HashMap<>();
        ArrayList<String> cadenas  ;
        
        for (int i = 0; i < anagrams.size() ; i++) {
            String aux = anagrams.get(i);
            char [] caracteres = aux.toCharArray();
            Arrays.sort(caracteres);
            String restauracion_string = new String(caracteres);
            if (!hash.containsKey(restauracion_string)){
                cadenas = new ArrayList<>();
                cadenas.add(aux);
                hash.put(restauracion_string,cadenas);
            }else {
                ArrayList<String> lis_aux = hash.get(restauracion_string);
                lis_aux.add(aux);
                hash.replace(restauracion_string,lis_aux);
            }
        }
        for (Map.Entry<String, ArrayList<String>> get : hash.entrySet()) {
            ArrayList<String> lis = get.getValue();
            listado.add(lis);
        }
        return listado;
    }
    public static void main(String[] args) {
        List<String> cadenas = new ArrayList<>(Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat"));
        System.out.println("los anagramas son :"+ group_anagrams(cadenas));

    }
}
