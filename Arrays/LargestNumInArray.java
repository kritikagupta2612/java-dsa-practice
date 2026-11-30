import java.util.*;
public class LargestNumInArray{
    public static void main(String[] args) {
        int arr[] = {10,45,55,21,52,13};
        int n = arr.length;
        int largest = arr[0];
        for(int i = 0; i<n; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }

        }
        System.out.print("largest is: " + largest);
    }
    
    
}