import java.util.*;

public class print_one_to{
    static int recur(int n){
        // System.out.println(n);
        if(n==1)return 1;
        return n*recur(n-1);
    }
    public static void main(String[] args) {
        int n=5;
        
        System.out.println(recur(n));
    }
}