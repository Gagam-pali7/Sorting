import java.util.*;

public class Bubble{

    public static void main(String arg []){

        int[] arr = {4,7,0,1,2,3,9,5,6,8};

        for(int i = 0 ; i < arr.length ; ++i){

            for(int j = i+1; j < arr.length ; ++j){

                if(arr [i] > arr[j]){

                    int stor = arr[i] ;

                    arr[i] = arr[j];

                    arr[j] = stor ;
                }
            }
        }
        System.out.print(Arrays.toString(arr));
    }
}