// Write a Java program to print Pascal's Triangle for a given number of rows. In Pascal's Triangle, each row starts and ends with 1, and every other element is the sum of the two elements directly above it in the previous row. Display the triangle in a properly formatted triangular pattern for the specified number of rows.

package Strings;

public class PascalsTriangle {
    
    public static void main(String args[]){
        int rows = 6, col = 1;

        for(int i = 0; i < rows; i++){

            for(int space = 1; space < rows - i; ++space){
                System.out.print(" ");
            }

            col = 1;

            for(int j = 0; j <= i; j++){

                if(j == 0){
                    col = 1;
                }
                else{
                    col = col * (i - j + 1) / j;
                }

                System.out.printf("%4d", col);
            }

            System.out.println();
        }
    }
}
