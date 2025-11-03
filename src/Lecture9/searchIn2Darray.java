package Lecture9;

import java.util.Arrays;

public class searchIn2Darray {
    public static void main(String[] args) {
        int arr[][]={
                {95,18,67,65},
                {14,75,65,12,14,15,16},
                {52,340}
        };
        int target= 15;
        int[] ans = search(arr,target);
        System.out.println(Arrays.toString(ans));

        System.out.println( maxIn2DArray(arr));
    }

    static int[] search(int[][] arr,int target){

        for(int i=0 ; i< arr.length ; i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]==target){
                    return  new int[]{i,j};
                }
            }
        }
        return  new int[]{-1,-1};
    }

    static int maxIn2D(int[][] arr){
//        int maxInt=arr[0][0];
        int maxInt= Integer.MIN_VALUE;
        for(int i=0 ; i< arr.length ; i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]>maxInt){
                    maxInt=arr[i][j];
                }
            }
        }
       return maxInt;
    }
    static int maxIn2DArray(int[][] arr){
        int maxInt= Integer.MIN_VALUE;
        for(int[] row :arr){
            for(int element:row){
                if(element>maxInt){
                    maxInt=element;
                }
            }
        }
        return maxInt;
    }
}
