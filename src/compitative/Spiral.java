package compitative;
import java.util.*;

public class Spiral {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();   // number of rows
        int n = sc.nextInt();   // number of columns

        int[][] matrix = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        List<Integer> result = spiralOrder(matrix);

        // Printing result
        for (int num : result) {
            System.out.print(num + " ");
        }

        sc.close();
    }

    public static List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> result = new ArrayList<>();

        if (matrix == null || matrix.length == 0)
            return result;

        int rowBegin = 0;
        int rowEnd = matrix.length - 1;
        int colBegin = 0;
        int colEnd = matrix[0].length - 1;

        while (rowBegin <= rowEnd && colBegin <= colEnd) {

            // Move Right
            for (int j = colBegin; j <= colEnd; j++)
                result.add(matrix[rowBegin][j]);
            rowBegin++;

            // Move Down
            for (int j = rowBegin; j <= rowEnd; j++)
                result.add(matrix[j][colEnd]);
            colEnd--;

            // Move Left
            
                for (int j = colEnd; j >= colBegin; j--)
                    result.add(matrix[rowEnd][j]);
                rowEnd--;
            

            // Move Up
           
                for (int j = rowEnd; j >= rowBegin; j--)
                    result.add(matrix[j][colBegin]);
                colBegin++;
            
        }

        return result;
    
    }
}



