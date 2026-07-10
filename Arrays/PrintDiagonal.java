//Given a 2D matrix, print all elements of the given matrix in diagonal order. 
/**
 * 1 2 3 4
 * 5 6 7 8
 * 9 10 11 12
 * 13 14 15 16
 * 17 18 19 20
 */

//output
/**
 * 1
 * 5 2
 * 9 6 3
 * 13 10 7 4
 * 17 14 11 8
 * 18 15 12
 * 19 16
 * 20
 */

/**package Arrays;

public class PrintDiagonal {

    static int R,C;
    static void diagonal(int arr[][]){
        R = arr.length;
        C = arr[0].length;
        for(int k=0;k<R;k++){
            System.out.print(arr[k][0]+" ");
            int i=k-1;
            int j=1;
            while(isValid(i,j)){
                System.out.println(arr[i][j] + " ");
                i--;
                j++;
            }
            System.out.println();
        }

        for(int k=1;k<C;k++){
            System.out.print(arr[R-1][k]+" ");
            int i=R-2;
            int j=k+1;
            while(isValid(i,j)){
                System.out.println(arr[i][j] + " ");
                i--;
                j++;
            }
            System.out.println();
        }
    }

    static boolean isValid(int i, int j){
        if(i<0 || i>=R || j<0 || j>=C){
            return false;
        }
        return true;
    }

    public static void main(String args[]){
        int arr[][] = {
            {1,2,3,4}, {5,6,7,8},{9,10,11,12},{13,14,15,16},{17,181,19,20}
        };
        diagonal(arr);
    }
    
}**/

package Arrays;

public class PrintDiagonal {

    static int R, C;

    static void diagonal(int arr[][]) {

        R = arr.length;
        C = arr[0].length;

        // Print diagonals starting from first column
        for (int k = 0; k < R; k++) {

            System.out.print(arr[k][0] + " ");

            int i = k - 1;
            int j = 1;

            while (isValid(i, j)) {
                System.out.print(arr[i][j] + " ");
                i--;
                j++;
            }

            System.out.println();
        }

        // Print diagonals starting from last row
        // Start from column 1 to avoid repeating the first diagonal
        for (int k = 1; k < C; k++) {

            System.out.print(arr[R - 1][k] + " ");

            int i = R - 2;
            int j = k + 1;

            while (isValid(i, j)) {
                System.out.print(arr[i][j] + " ");
                i--;
                j++;
            }

            System.out.println();
        }
    }

    static boolean isValid(int i, int j) {
        return (i >= 0 && i < R && j >= 0 && j < C);
    }

    public static void main(String[] args) {

        int arr[][] = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16},
                {17, 18, 19, 20}
        };

        diagonal(arr);
    }
}
