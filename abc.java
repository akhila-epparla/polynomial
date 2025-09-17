import java.util.Scanner;

public class abc {

    // Solve 3x3 linear system A * sol = B using Gaussian elimination
    // A is 3x3, B is length-3. Returns solution array length-3, or null if singular.
    public static double[] solve3x3(double[][] A, double[] B) {
        // Make augmented matrix (3 x 4)
        double[][] M = new double[3][4];
        for (int i = 0; i < 3; i++) {
            System.arraycopy(A[i], 0, M[i], 0, 3);
            M[i][3] = B[i];
        }

        // Forward elimination
        for (int col = 0; col < 3; col++) {
            // Find pivot row
            int pivot = col;
            for (int r = col + 1; r < 3; r++) {
                if (Math.abs(M[r][col]) > Math.abs(M[pivot][col])) pivot = r;
            }
            // If pivot is (near) zero -> singular
            if (Math.abs(M[pivot][col]) < 1e-12) return null;

            // Swap if needed
            if (pivot != col) {
                double[] tmp = M[pivot];
                M[pivot] = M[col];
                M[col] = tmp;
            }

            // Normalize pivot row (optional) and eliminate below
            for (int r = col + 1; r < 3; r++) {
                double factor = M[r][col] / M[col][col];
                for (int c = col; c < 4; c++) {
                    M[r][c] -= factor * M[col][c];
                }
            }
        }

        // Back substitution
        double[] x = new double[3];
        for (int i = 2; i >= 0; i--) {
            double sum = M[i][3];
            for (int j = i + 1; j < 3; j++) sum -= M[i][j] * x[j];
            if (Math.abs(M[i][i]) < 1e-12) return null;
            x[i] = sum / M[i][i];
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read degree n (power of x for 'a' term is n; 'b' term is n-1)
        System.out.print("Enter n (degree for ax^n + bx^(n-1) + c): ");
        int n = sc.nextInt();

        double[] xs = new double[3];
        double[] ys = new double[3];

        System.out.println("Enter three pairs x and F(x) (each pair on new line):");
        for (int i = 0; i < 3; i++) {
            System.out.print("x" + (i+1) + " F(x" + (i+1) + "): ");
            xs[i] = sc.nextDouble();
            ys[i] = sc.nextDouble();
        }

        // Build 3x3 coefficient matrix and RHS vector
        double[][] A = new double[3][3];
        double[] B = new double[3];
        for (int i = 0; i < 3; i++) {
            double xi = xs[i];
            // a * xi^n + b * xi^(n-1) + c = yi
            A[i][0] = Math.pow(xi, n);       // coefficient for a
            A[i][1] = Math.pow(xi, n - 1);   // coefficient for b
            A[i][2] = 1.0;                   // coefficient for c
            B[i] = ys[i];
        }

        double[] sol = solve3x3(A, B);
        if (sol == null) {
            System.out.println("System is singular or nearly singular. Can't solve uniquely.");
        } else {
            double a = sol[0], b = sol[1], c = sol[2];
            System.out.printf("a = %.10f\n", a);
            System.out.printf("b = %.10f\n", b);
            System.out.printf("c = %.10f\n", c);
            System.out.println("Value of c (printed): " + c);
        }

        sc.close();
    }
}