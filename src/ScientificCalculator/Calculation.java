package ScientificCalculator;

public class Calculation implements Calculator {

    @Override
    public double add(double a, double b) {
        return a + b;
    }

    @Override
    public double subtract(double a, double b) {
        return a - b;
    }

    @Override
    public double multiply(double a, double b) {
        return a * b;
    }

    @Override
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }

    @Override
    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    @Override
    public double sine(double a) {
        return Math.sin(Math.toRadians(a));
    }

    @Override
    public double cosine(double a) {
        return Math.cos(Math.toRadians(a));
    }

    @Override
    public double tangent(double a) {
        return Math.tan(Math.toRadians(a));
    }

    @Override
    public double squareRoot(double a) {
        if (a < 0) {
            throw new ArithmeticException("Square root of negative number");
        }
        return Math.sqrt(a);
    }

    @Override
    public double logarithm(double a) {
        if (a <= 0) {
            throw new ArithmeticException("Logarithm of non-positive number");
        }
        return Math.log10(a);
    }

    @Override
    public double exponential(double a) {
        return Math.exp(a);
    }
}