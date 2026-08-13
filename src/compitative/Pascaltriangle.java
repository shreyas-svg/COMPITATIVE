package compitative;
import java.util.*;

public class Pascaltriangle {
    public static void main(String[] args) {

        int numRows = 5;

        List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {

            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    row.add(
                        triangle.get(i - 1).get(j - 1) +
                        triangle.get(i - 1).get(j)
                    );
                }
            }

            triangle.add(row);
        }

        System.out.println(triangle);
    }
}
