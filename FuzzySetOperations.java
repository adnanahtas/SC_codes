import java.util.Scanner;

public class FuzzySetOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Size of fuzzy sets
        System.out.print("Enter the number of elements in fuzzy sets: ");
        int n = sc.nextInt();

        double[] A = new double[n];
        double[] B = new double[n];

        // Input membership values for set A
        System.out.println("Enter membership values for set A (0 to 1):");
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextDouble();
        }

        // Input membership values for set B
        System.out.println("Enter membership values for set B (0 to 1):");
        for (int i = 0; i < n; i++) {
            B[i] = sc.nextDouble();
        }

        double[] union = new double[n];
        double[] intersection = new double[n];
        double[] complementA = new double[n];

        // Calculate operations
        for (int i = 0; i < n; i++) {
            union[i] = Math.max(A[i], B[i]); // Union
            intersection[i] = Math.min(A[i], B[i]); // Intersection
            complementA[i] = 1 - A[i]; // Complement of A
        }

        // Display results
        System.out.println("Union: ");
        display(union);

        System.out.println("Intersection: ");
        display(intersection);

        System.out.println("Complement of A: ");
        display(complementA);

        sc.close();
    }

    
    static void display(double[] set) {
        for (double val : set) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}