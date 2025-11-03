package Lecture9;

public class findMin {
    public static void main(String[] args) {

        int[] arr={95,54,65,84,67,885,114};
        System.out.println(minInArray(arr));
    }
    static int minInArray(int[] arr){
        int currentMin = arr[0];
        for(int i:arr){
            if(i < currentMin){
                currentMin=i;
            }
        }
        return currentMin;
    }
}
