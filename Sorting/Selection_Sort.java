//Time Complexity -> O(n^2)

public class Selection_Sort {
    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+ " ");
        }
    }
    public static void main(String args[]){

        int[] arr = {7,8,3,1,2};
        int temp;

        for (int i = 0; i < arr.length - 1; i++) {
            int min = arr[i];
            int minIndex = i;
            for (int j = i + 1; j < arr.length ; j++) {

                if (min > arr[j]) {
                    min = arr[j];
                    minIndex = j;
                }
            }
            temp = arr[i];
            arr[i] =arr[minIndex];
            arr[minIndex] = temp;
        }
        printArr(arr);
    
}
}