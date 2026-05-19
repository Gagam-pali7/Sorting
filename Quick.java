import java.util.*;

public class Quick{
    public static void main(String arg []){

       int arr[] = {7,8,3,5,10,2,8};
       QuickSort(arr, 0 , arr.length -1);

       System.out.print(Arrays.toString(arr)); 

    }

    public static void QuickSort(int[] arr , int start , int last ){

        if(start >= last) return; 

        int st = start;
        int end = last;

        int mid = (st + end)/2;

        while(st <= end){

            while(arr[st] < arr[mid]){
                st++;
            }

            while(arr[end] > arr[mid]){
                end--;
            }

            if(st <= end){

                int stor = arr[st];
                arr[st] = arr[end];
                arr[end] = stor;
                st++;
                end--;
            }
        }
        QuickSort(arr , start , end);
        QuickSort(arr , st ,  last);

    }


}