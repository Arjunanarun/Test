package Sorting;

import java.util.*;

public class quick {

    static int partition(int[] arr, int l,int n){
        int i=l-1;
        
        int pivot=arr[n];
        for(int j=l;j<n;j++){
            if(arr[j]<pivot){
                i++;
                swap(arr,i,j);
            }
        }
        swap(arr,i+1,n);
        return i+1;

    }
    static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }


    static void quicki(int[] arr, int low,int high){
        if(low<high){
            int p=partition(arr,low,high);

            quicki(arr, low, p-1);
            quicki(arr, p+1, high);
        }
    }

        
    


    public static void main(String[] args) {
        int[] arr={5,1,2,4,3,7,9};
        int n=5;

        quicki(arr, 0, n-1);
        System.out.println(Arrays.toString(arr));
    }
    

    
}
