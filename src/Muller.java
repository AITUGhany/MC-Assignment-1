import java.util.function.Function;

public class Muller {
    public static double muller(Function<Double, Double> f, double x0, double x1, double x2,
                                double tolerance, int maxIterations) {
        double fx0 = f.apply(x0);
        double fx1 = f.apply(x1);
        double fx2 = f.apply(x2);

        for (int i = 0; i < maxIterations; i++) {
            double h1 = x1 - x0;
            double h2 = x2 - x1;

            if (Math.abs(h1) < 1e-15 || Math.abs(h2) < 1e-15) {
                throw new ArithmeticException("Points are too close for Müller's method");
            }

            double delta1 = (fx1 - fx0) / h1;
            double delta2 = (fx2 - fx1) / h2;

            double a = (delta2 - delta1) / (h1 + h2);
            double b = delta2 + a * h2;
            double c = fx2;

            double discriminant = b * b - 4 * a * c;

            double denominator;
            if (b >= 0) {
                denominator = b + Math.sqrt(discriminant);
            } else {
                denominator = b - Math.sqrt(discriminant);
            }

            if (Math.abs(denominator) < 1e-15) {
                throw new ArithmeticException("Denominator is zero in Müller's formula");
            }

            double x3 = x2 - (2 * c) / denominator;
            double fx3 = f.apply(x3);

            if (Math.abs(fx3) < tolerance) {
                System.out.println("Müller's method converged in " + (i+1) + " iterations");
                return x3;
            }

            x0 = x1; fx0 = fx1;
            x1 = x2; fx1 = fx2;
            x2 = x3; fx2 = fx3;
        }

        throw new RuntimeException("Müller's method did not converge within " + maxIterations + " iterations");
    }

    public static void main(String[] args) {
        Function<Double, Double> f1 = x -> Math.cos(x) - x * Math.exp(x);

        try {
            double root1 = muller(f1, -1.0, 0.0, 1.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root1);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> f2 = x -> Math.pow(x, 4) - 3*Math.pow(x, 3) + Math.pow(x, 2) + x + 1;

        try {
            double root2 = muller(f2, -1.0, 0.0, 1.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root2);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> f3 = x -> Math.pow(x, 3) - 2*x - 5;

        try {
            double root3 = muller(f3, 1.0, 2.0, 3.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root3);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}