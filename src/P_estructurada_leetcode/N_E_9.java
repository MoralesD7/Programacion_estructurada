package P_estructurada_leetcode;
//Dado un array y un objetivo, encuentra dos números que sumen ese objetivo.
/*
nums = [2, 7, 11, 15]
objetivo = 9
* */
public class N_E_9 {
    public static void main(String[] args) {
        //como tal pues el usuario no podria insertar el objetivo ya que no podria crear un arreglo tan grande
        //mi objetivo lo defino yo
        //Declaracion del array
        int [] array = {6,7,9,5,4,1,3,2,};

        int obj = 13,a,b ;

        for (int i = 0; i <array.length; i++) {
            for (int j = i+1; j < array.length; j++) {
                if(array[i]+array[j]== obj){
                    a = array[i];
                    b= array[j];
                    System.out.println("Se cumplio el objetivo con los valores:"+a+","+b);
                }
            }
        }
    }
}
