public class GenericNumeric<T extends Number> {

    private T value;

    public GenericNumeric(T value) {
        this.value = value;
    }

    public double getReciprocal() {
        if (value.doubleValue() == 0) {
            throw new ArithmeticException("Cannot calculate reciprocal of zero.");
        }
        return 1.0 / value.doubleValue();
    }

    public double getFractionalPart() {
        return value.doubleValue() - Math.floor(value.doubleValue());
    }

    public static <U extends Number, V extends Number> boolean compareAbsolute(U num1, V num2) {
        return Math.abs(num1.doubleValue()) == Math.abs(num2.doubleValue());
    }

    public T getValue() {
        return value;
    }
}
