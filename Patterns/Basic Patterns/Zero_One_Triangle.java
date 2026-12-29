//Make the matrix and calculate position for each and from there identify the similarity in sum of i + j that is even = 1 and odd = 0

public class Zero_One_Triangle {
    public static void main(String args[]){
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i+j)%2 == 0) {
                    System.out.print(1);
                }
                else{
                    System.out.print(0);
                }
            }
            System.out.println();
        }
    }
}
