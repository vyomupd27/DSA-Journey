public class Remove_Element {
    public static void main(String args[]){

        int[] arr = {0,1,2,2,3,0,4,2};
        int val = 2;
        int re = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != val) {
                arr[re] = arr[i];
                re++;
            }
        }

        System.out.println(re);
    }
}
