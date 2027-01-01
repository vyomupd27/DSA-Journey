public class Missing_Number {
    public static void main(String args[]){

        int[] arr = {0,1,2,3,5,6};
        int n = arr.length;

        int max_sum = n*(n+1) / 2;
        int arr_sum = 0;
        int missing = 0;

        for (int i = 0; i < arr.length; i++) {
            arr_sum = arr_sum + arr[i];
        }

        
        missing = max_sum - arr_sum;

        System.out.println(missing);
    }
}
