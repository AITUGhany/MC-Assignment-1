import java.util.function.Function;

public class Secant {
    public static double secant(Function<Double, Double> f, double x0, double x1,
                                double tolerance, int maxIterations) {
        double fx0 = f.apply(x0);
        double fx1 = f.apply(x1);
        double x = x1;

        for (int i = 0; i < maxIterations; i++) {
            if (Math.abs(fx1 - fx0) < 1e-15) {
                throw new ArithmeticException("Denominator is zero in secant formula");
            }

            double xNext = x1 - fx1 * (x1 - x0) / (fx1 - fx0);
            double fxNext = f.apply(xNext);

            if (Math.abs(xNext - x) < tolerance || Math.abs(fxNext) < tolerance) {
                System.out.println("Secant converged in " + (i+1) + " iterations");
                return xNext;
            }

            x0 = x1; fx0 = fx1;
            x1 = xNext; fx1 = fxNext;
            x = xNext;
        }

        throw new RuntimeException("Secant did not converge within " + maxIterations + " iterations");
    }

    public static void main(String[] args) {
        Function<Double, Double> f1 = x -> Math.pow(x, 3) - 2*x - 5;

        try {
            double root1 = secant(f1, 2.0, 3.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root1);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> f2 = x -> Math.exp(-x) - x;

        try {
            double root2 = secant(f2, 0.0, 1.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root2);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> f3 = x -> Math.cos(x) - x;

        try {
            double root3 = secant(f3, 0.5, 1.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root3);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}