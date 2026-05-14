package Termwork;
/*3) Program to find the saddle point coordinates in a given matrix. A saddle point is an element of the matrix, which is the minimum element in its row and the maximum in its column.
For example, consider the matrix given below
Mat[3][3]
1 2 3
 4 5 6
7 8 9
Here, 7 is the saddle point because it is the minimum element in its row and maximum element in its column.
*/
public class p3main {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        findSaddlePoint(matrix);
    }

    public static void findSaddlePoint(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int i = 0; i < rows; i++) {
            int minRowValue = matrix[i][0];
            int minColIndex = 0;
            
            // Find the minimum element in the current row
            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < minRowValue) {
                    minRowValue = matrix[i][j];
                    minColIndex = j;
                }
            }

            boolean isSaddlePoint = true;
            
            // Check if the found minimum element is the maximum in its column
            for (int k = 0; k < rows; k++) {
                if (matrix[k][minColIndex] > minRowValue) {
                    isSaddlePoint = false;
                    break;
                }
            }

            // If it is a saddle point, print its coordinates
            if (isSaddlePoint) {
                System.out.println("Saddle point found at: (" + i + ", " + minColIndex + ")");
                System.out.println("Saddle point value: " + minRowValue);
                return;
            }
        }

        System.out.println("No saddle point found in the matrix.");
    }
}

