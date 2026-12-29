//First draw the upper pattern by noticing the relation between the stars and the spaces that is count them and see and then code and for lower part reverse the conditions so that reverse is printed

public class Butterfly_pattern {

    public static void main(String args[]){
        int n =4;

        for (int i = 1; i <= n; i++) {
            //Stars LHS
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            //Spaces
            for (int j = 1; j <= 2*(n-i); j++) {
                System.out.print(" ");
            }
            //Stars RHS
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = n; i >= 1; i--) {
            //Stars LHS
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            //Spaces
            for (int j = 1; j <= 2*(n-i); j++) {
                System.out.print(" ");
            }
            //Stars RHS
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}