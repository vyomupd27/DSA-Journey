public class Remove_Zeros {

    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void main(String args[]){

        int[] arr = {0,1,0,3,12};
        int mz = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[mz] = arr[i];
                mz++;
            }
        }

        for (int i = mz; i < arr.length; i++) {
            arr[i] = 0;
        }

        printArr(arr);
    }
}
