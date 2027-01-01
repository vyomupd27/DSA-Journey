public class Rotate_Array {

    public static void reverseArr(int[] arr, int start, int end){
        int temp;

        while (start < end) {
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void main(String args[]){

        int[] arr = {1,2,3,4,5};
        
        int k = 2;
        k = k % arr.length;             //Calculates efficient rotation number for ex if k > n like k = 7 and n = 5 so rotation = 2

        reverseArr(arr, 0, arr.length - 1);
        reverseArr(arr, 0, k - 1);
        reverseArr(arr, k, arr.length - 1);

        printArr(arr);
    }
}
