package Sorting;

class   Selectionsort {
    public void sorting(int n, int [] arr ){
        for(int i = 0; i <= n-2 ; i++){
            int mini = i;
            for(int j= i; j <= n-1; j++ ){
                if(arr[j]<arr[mini]){
                    mini = j;
                }
            }
            int temp = arr[mini];
            arr[mini] = arr[i];
            arr[i] = temp;
        }
       
    }
public static void main(String[] args) {
     int[] arr ={13,46, 24, 52, 20, 9};
     int n = arr.length;
     Selectionsort obj = new Selectionsort();
     obj.sorting( n ,  arr);
     for(int i = 0; i< n; i++ ){
        System.out.println(arr[i]);
     }

}   
}
