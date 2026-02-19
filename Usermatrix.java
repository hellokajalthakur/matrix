//wap to print user define matrix 

//read no of rows and no. of column from user
//create matrix using new int[ rows ]and [column]
//read element using nested loop
//print the matrix
import java.util.Scanner;

public class Usermatrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows, cols;

        System.out.println("Enter the number of rows:");
        rows = sc.nextInt();

        System.out.println("Enter the number of columns:");
        cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matrix is:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}

