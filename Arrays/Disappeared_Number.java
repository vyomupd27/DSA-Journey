import java.util.ArrayList;
import java.util.List;

public class Disappeared_Number {
    public static void main(String args[]){

        int[] arr = {1,2,3,4,6,7};
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int index = Math.abs(arr[i]) - 1;
            if (arr[index] < 0) {
                continue;
            }
            arr[index] *= -1;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                result.add(i + 1);
            }
        }

        System.out.println(result);
    }
}

//pending

