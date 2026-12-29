import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int s=sc.nextInt();
            int[] arr=new int[n];
            for(int i=0;i<n;i++)arr[i]=sc.nextInt();
            System.out.println(subsetSum(arr,0,0,s)?"YES":"NO");
        }
    }
    static boolean subsetSum(int[] arr,int idx,int sum, int k){
        if(idx==arr.length)return sum==k;
        return (subsetSum(arr,idx+1,sum+arr[idx],k) || subsetSum(arr,idx+1,sum,k));
    }
}
