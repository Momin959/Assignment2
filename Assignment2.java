import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        
        System.out.println("Enter matrix elements:");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        
        System.out.println("Row Sums:");
        for(int i = 0; i < n; i++) {
            int sum = 0;
            for(int j = 0; j < n; j++) {
                sum += matrix[i][j];
            }
            System.out.println("Row " + (i+1) + " Sum = " + sum);
        }

        
        System.out.println("Column Sums:");
        for(int j = 0; j < n; j++) {
            int sum = 0;
            for(int i = 0; i < n; i++) {
                sum += matrix[i][j];
            }
            System.out.println("Column " + (j+1) + " Sum = " + sum);
        }

        int diagonalSum = 0;
        for(int i = 0; i < n; i++) {
            diagonalSum += matrix[i][i];
        }
        System.out.println("Main Diagonal Sum = " + diagonalSum);

        int reverseSum = 0;
        for(int i = 0; i < n; i++) {
            reverseSum += matrix[i][n-1-i];
        }
        System.out.println("Reverse Diagonal Sum = " + reverseSum);

        sc.close();
    }
}