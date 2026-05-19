import java. util.*;

public class Selection{
    public static void main(String arg []){
        int [] arr =  {6,5,5,9,7,4,3,4,2};

       for(int i = 0 ; i < arr.length -1 ; i++){

            int min = i;

            for(int j = i+1 ; j < arr.length ; j++){
               
               if (arr[min] > arr[j]) min = j;
            }

        int stor = arr[min];
        arr[min] = arr[i];
        arr[i] = stor;
       }

       System.out.print(Arrays.toString(arr));

    }

    
}