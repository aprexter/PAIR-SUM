package PairSum;

import java.util.Arrays;
import java.util.Scanner;

public class Arr2Sum {
    public static void poar(int p[],int ele){
        int i=0,j=p.length-1;
        while(i<j){
            if(p[i]+p[j]>ele){
                j--;
            }
            else if(p[i]+p[j]==ele){
                System.out.println(p[i]+" "+p[j]);
                i++;
                j--;
            }
            else{
                i++;

            }
        }
    }
    public int[] pair(int p[], int ele) {
        int obj[] = new int[p.length];
        int i,j;
        for(i=0;i<p.length-1;i++){
            for(j=i+1;j<p.length;j++){
                if(p[i]+p[j]==ele){
                    System.out.println(p[i]+" "+p[j]);
                }

            }
        }

        return obj;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = {2,5,8,10,11,13,15,17};
        System.out.println("Enter the element you want the pair");
        int ele=sc.nextInt();

        Arr2Sum.poar(a,ele);



    }
}
