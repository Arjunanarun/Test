package Sorting;
import java.util.*;
public class selection {
    static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        }
    public static void main(String[] args) {
        int[] arr={5,1,2,4,3};
        int n=5;
        int j;
         for(int i=0;i<n;i++){
            int min=1000;
            int minidx=0;
            for(j=i;j<n;j++){
                if(arr[j]<min){
                    min=arr[j];
                    minidx=j;
                }
            }
            swap(arr,i,minidx);
         }
         System.out.println(Arrays.toString(arr));
    }
}
