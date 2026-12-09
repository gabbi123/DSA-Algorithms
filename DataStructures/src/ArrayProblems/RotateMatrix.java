package ArrayProblems;

//Given an image represented by an NxN matrix write a method to rotate the image by 90 degrees.
//You have to rotate the image in-place, which means you have to modify the input 2D matrix directly.
//DO NOT allocate another 2D matrix and do the rotation.
/*
    1, 2, 3         7, 4, 1
    4, 5, 6  ---->  8, 5, 2
    7, 8, 9         9, 6, 3

    1, 2, 3, 4          4, 9, 5, 1
    5, 6, 7, 8   --->   5, 1, 6, 2
    9, 1, 2, 3          6, 2, 7, 3
    4, 5, 6, 7          7, 3, 8, 4

*/

import java.util.Arrays;

public class RotateMatrix {
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4,5,6}, {7,8,9}};
        rotateMatrix(matrix);
    }

    public static void rotateMatrix(int[][] matrix) {
        if(matrix.length == 0 || matrix.length != matrix[0].length) return;

        int n = matrix.length;

        for(int layer = 0; layer < n/2; layer++) {
            int first = layer;
            int last = n - layer - 1;

            for(int i = first; i < last; i++) {
                int offset = i - first;
                int top = matrix[first][i];

                // left --> top
                matrix[first][i] = matrix[last - offset][first];

                // bottom --> left
                matrix[last - offset][first] = matrix[last][last - offset];

                // right --> bottom
                matrix[last][last - offset] = matrix[i][last];

                //top --> right
                matrix[i][last] = top;

            }
        }
    }
}
