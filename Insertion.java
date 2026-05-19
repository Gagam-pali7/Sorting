import java.util.*;

public class Insertion{

    public static void main(String arg []){

        int [] arr =  {6,5,5,9,7,4,3,4,2};

        for(int i = 1 ; i < arr.length ; i++){

            for(int j = i ; j > 0 ; j--){

                if(arr[j-1] > arr[j]){
                    int stor = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = stor;
                }else{
                    break;
                }
            }
        }
        System.out.print(Arrays.toString(arr));
        

    }

 
}