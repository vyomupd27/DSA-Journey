public class Search_Insert_Position {
    public static void main(String args[]){

        int[] arr = {1,3,4,5,6};
        int target = 7;

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high)/2;

            if (target == arr[mid]) {
                System.out.println("Found at index " + mid);
                break;
            }
            else if (target > arr[mid]) {
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        System.out.println(high+1);

    }
}
