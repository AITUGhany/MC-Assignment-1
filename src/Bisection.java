import java.util.function.Function;

public class Bisection {
    public static double bisection(Function<Double, Double> f, double a, double b, double tolerance, int maxIterations) {
        double fa = f.apply(a);
        double fb = f.apply(b);

        if (fa * fb > 0) {
            throw new IllegalArgumentException("Function must have opposite signs at endpoints");
        }

        for (int i = 0; i < maxIterations; i++) {
            double c = (a + b) / 2;
            double fc = f.apply(c);

            if (Math.abs(fc) < tolerance || (b - a) / 2 < tolerance) {
                System.out.println("Bisection converged in " + (i+1) + " iterations");
                return c;
            }

            if (fa * fc < 0) {
                b = c;
                fb = fc;
            } else {
                a = c;
                fa = fc;
            }
        }

        throw new RuntimeException("Bisection did not converge within " + maxIterations + " iterations");
    }

    public static void main(String[] args) {
        Function<Double, Double> f = x -> Math.pow(x, 3) - x - 2;
        double a = 1.0;
        double b = 2.0;
        double tolerance = 0.001;
        int maxIterations = 100;

        System.out.println("Finding root of x^3 - x - 2 = 0 on interval [1, 2]");
        try {
            double root = bisection(f, a, b, tolerance, maxIterations);
            System.out.printf("Found root: %.6f\n", root);
            System.out.printf("Function value at root: %.10f\n", f.apply(root));
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println("\nFinding root of e^x - x^2 = 0 on interval [-2, 0]");
        Function<Double, Double> f2 = x -> Math.exp(x) - x * x;
        double a2 = -2.0;
        double b2 = 0.0;

        try {
            double root2 = bisection(f2, a2, b2, 0.0001, 50);
            System.out.printf("Found root: %.6f\n", root2);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}