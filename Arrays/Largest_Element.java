// Problem: Largest Element in array
// Link: Custom
// Time Complexity: O(n)
// Space Complexity: O(1)

public class Largest_Element {

    public static void maxElement(int[] arr){
        int max = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Max element in array: " + max);
    }

    public static void main(String args[]){

        int[] arr = {7,8,3,1,2,6};

        maxElement(arr);

    }
    
}