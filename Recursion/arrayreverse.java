import java.util.*;
public class arrayreverse {
    static void recur(int[] arr,int s,int e){
        if(s<e){
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;
            recur(arr,s+1,e-1);
        }
    }
    public static void main(String[] args) {
        int[] ar={1,2,3,4,5,6};
        recur(ar,0,5);
        System.out.println(Arrays.toString(ar));
    }
}
