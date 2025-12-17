import java.util.function.Function;

public class False_position {
    public static double falsePosition(Function<Double, Double> f, double a, double b,
                                       double tolerance, int maxIterations) {
        double fa = f.apply(a);
        double fb = f.apply(b);

        if (fa * fb > 0) {
            throw new IllegalArgumentException("Function must have opposite signs at endpoints");
        }

        for (int i = 0; i < maxIterations; i++) {
            double c = (a * fb - b * fa) / (fb - fa);
            double fc = f.apply(c);

            if (Math.abs(fc) < tolerance) {
                System.out.println("False position converged in " + (i+1) + " iterations");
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

        throw new RuntimeException("False position did not converge within " + maxIterations + " iterations");
    }

    public static void main(String[] args) {
        Function<Double, Double> f1 = x -> 2*Math.exp(x)*Math.sin(x) - 3;

        try {
            double root1 = falsePosition(f1, 0.0, 1.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root1);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> f2 = x -> Math.pow(x, 3) - 3*x + 1;

        try {
            double root2 = falsePosition(f2, 0.0, 1.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root2);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> f3 = x -> Math.exp(x) - Math.pow(x, 2);

        try {
            double root3 = falsePosition(f3, -2.0, 0.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root3);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
