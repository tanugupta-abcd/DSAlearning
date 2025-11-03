package Lecture9;

public class linearSearch {

    public static void main(String[] args) {

        int[] arr = {1,2,3,14,51,6,41,5,8,74,55};
        int num=55;
        System.out.println(linearSearchInArray(arr,num));
    }

    static int linearSearchInArray(int[] arr , int num){
        if(arr.length==0){
            return -1;
        }
        for(int i = 0; i< arr.length ; i++){
            if(arr[i]==num) {
                System.out.println("found number "+num +" at index "+i);
                return i;
            }
        }
        System.out.println("not found.");
        return -1;
    }
    static boolean linearSearchInArray2(int[] arr , int num){
        if( arr.length == 0 ){
            return false;
        }
        for(int i :arr) {
            if (i == num) {
                return true;
            }
        }
        return false;
    }
}
