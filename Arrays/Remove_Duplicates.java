public class Remove_Duplicates {

    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void main(String args[]){

        int[] arr = {1,1,2,3,3};
        int k = 0;
        int rd = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[rd] != arr[i]) {
                rd++;
                k++;
                arr[rd] = arr[i];
            }
        }
        
        printArr(arr);
        System.out.println(k+1);
       
    }
}
