import java.util.function.Function;

public class Fixed_point {
    public static double fixedPoint(Function<Double, Double> g, double x0, double tolerance, int maxIterations) {
        double x = x0;

        for (int i = 0; i < maxIterations; i++) {
            double xNext = g.apply(x);

            if (Math.abs(xNext - x) < tolerance) {
                System.out.println("Fixed-point converged in " + (i+1) + " iterations");
                return xNext;
            }

            x = xNext;
        }

        throw new RuntimeException("Fixed-point did not converge within " + maxIterations + " iterations");
    }

    public static void main(String[] args) {
        Function<Double, Double> g1 = Math::cos;
        double x0_1 = 0.5;

        try {
            double root1 = fixedPoint(g1, x0_1, 1e-6, 100);
            System.out.printf("Fixed point: %.8f\n", root1);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> g2 = x -> Math.exp(-x);
        double x0_2 = 0.5;

        try {
            double root2 = fixedPoint(g2, x0_2, 1e-6, 100);
            System.out.printf("Fixed point: %.8f\n", root2);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> g3 = x -> Math.sqrt(-Math.log(x + 1));
        double x0_3 = 0.5;

        try {
            double root3 = fixedPoint(g3, x0_3, 1e-6, 100);
            System.out.printf("Fixed point: %.8f\n", root3);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}