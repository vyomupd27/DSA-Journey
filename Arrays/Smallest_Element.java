// Problem: Smallest Element in array
// Link: Custom
// Time Complexity: O(n)
// Space Complexity: O(1)

public class Smallest_Element {

    public static void minElement(int[] arr){
        int min = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Min element in array: " + min);
    }

    public static void main(String args[]){

        int[] arr = {7,8,3,1,2,6};

        minElement(arr);

    }
}
