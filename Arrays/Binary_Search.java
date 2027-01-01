public class Binary_Search {
    public static void main(String args[]){

        int[] arr = {1,2,3,4,5,6};
        int target = 5;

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

    }
}
