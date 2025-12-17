import java.util.function.Function;

public class Newton_Raphson {
    public static double newtonRaphson(Function<Double, Double> f, Function<Double, Double> df,
                                       double x0, double tolerance, int maxIterations) {
        double x = x0;

        for (int i = 0; i < maxIterations; i++) {
            double fx = f.apply(x);
            double dfx = df.apply(x);

            if (Math.abs(dfx) < 1e-15) {
                throw new ArithmeticException("Derivative is zero at x = " + x);
            }

            double xNext = x - fx / dfx;

            if (Math.abs(xNext - x) < tolerance || Math.abs(fx) < tolerance) {
                System.out.println("Newton-Raphson converged in " + (i+1) + " iterations");
                return xNext;
            }

            x = xNext;
        }

        throw new RuntimeException("Newton-Raphson did not converge within " + maxIterations + " iterations");
    }

    public static void main(String[] args) {
        Function<Double, Double> f1 = x -> Math.pow(x, 3) - 2*x - 5;
        Function<Double, Double> df1 = x -> 3*Math.pow(x, 2) - 2;

        try {
            double root1 = newtonRaphson(f1, df1, 2.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root1);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> f2 = x -> Math.cos(x) - x;
        Function<Double, Double> df2 = x -> -Math.sin(x) - 1;

        try {
            double root2 = newtonRaphson(f2, df2, 0.5, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root2);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        Function<Double, Double> f3 = x -> Math.exp(x) - 3*x;
        Function<Double, Double> df3 = x -> Math.exp(x) - 3;

        try {
            double root3 = newtonRaphson(f3, df3, 1.0, 1e-6, 100);
            System.out.printf("Root: %.8f\n", root3);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}