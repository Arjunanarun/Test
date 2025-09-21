package Sorting;
import java.util.*;
public class insertion {
    public static void main(String[] args) {
        int[] arr={5,1,2,4,3};
        int n=5;
        for(int i=1;i<n;i++){
            int j=i-1;
            int key=arr[i];
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        System.out.println(Arrays.toString(arr));
    }
}
