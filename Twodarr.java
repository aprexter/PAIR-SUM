package PairSum;

import java.util.*;


import static com.sun.org.apache.bcel.internal.classfile.Utility.printArray;

public class Twodarr {
    public static void jaggedArr(){
        int[][] arr={{1,2,3},{4,5,6},{7,8,9,10}};
        System.out.println(Arrays.deepToString(arr));
        for(int[] x:arr){
            for(int j:x){
                System.out.print(j);
            }
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                    System.out.print(arr[i][j]);
            }
        }
    }
    public static int[][] createArrayVarriable(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of rows do you want");
        int row=sc.nextInt();
        int arr[][]=new int[row][];
        for(int i=0; i<row;i++){
            System.out.println("enter no. of element you want in "+ i+"coloumn");
            int col=sc.nextInt();
            arr[i] =new int[col];
            for(int j=0; j<col;j++){
               arr[i][j]= sc.nextInt();
            }
        }
        return arr;
    }
    public  static ArrayList[] createArray(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of rows do you want");
        int row=sc.nextInt();
        ArrayList al[]=new ArrayList[row];
        int j=1;
        for(ArrayList x:al){
            x= new ArrayList();
            System.out.println("enter no. of column do you want in " + j +"coloumn");
            int n=sc.nextInt();
            System.out.println("enter the numbers");
            for(int i=1;i<=n;i++){

                int p=sc.nextInt();
                x.add(p);
            }
            j++;
        }

        return al;




    }

    public static void main(String[] args) {
        int arr[][]=Twodarr.createArrayVarriable();
        for(int[] x:arr){
            for(int j:x){
                System.out.println(j);

            }

        }
        System.out.println();

    }

}