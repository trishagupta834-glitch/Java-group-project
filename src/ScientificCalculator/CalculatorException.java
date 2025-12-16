	package ScientificCalculator;

	public class CalculatorException extends Exception {
	    public CalculatorException(String message) {
	        super(message);
	    }

	    public CalculatorException(String message, Throwable cause) {
	        super(message, cause);
	    }

	    public static class DivisionByZeroException extends CalculatorException {
	        public DivisionByZeroException() {
	            super("Division by zero is not allowed.");
	        }
	    }

	    public static class NegativeSquareRootException extends CalculatorException {
	        public NegativeSquareRootException() {
	            super("Cannot compute square root of a negative number.");
	        }
	    }

	    public static class InvalidLogarithmArgumentException extends CalculatorException {
	        public InvalidLogarithmArgumentException() {
	            super("Logarithm is only defined for positive numbers.");
	        }
	    }

	    public static class InvalidExpressionException extends CalculatorException {
	        public InvalidExpressionException(String message) {
	            super("Invalid expression: " + message);
	        }
	    }

	    public static class UndefinedVariableException extends CalculatorException {
	        public UndefinedVariableException(String variableName) {
	            super("Undefined variable: " + variableName);
	        }
	    }

	    public static class ParsingException extends CalculatorException {
	        public ParsingException(String message) {
	            super("Parsing error: " + message);
	        }
	    }
	}

