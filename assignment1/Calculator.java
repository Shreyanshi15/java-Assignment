public class Calculator {

    // Static variable shared across all instances — tracks total calculations
    private static int calculationCount = 0;

    // Overload 1: add two integers
    public int add(int a, int b) {
        calculationCount++;
        return a + b;
    }

    // Overload 2: add three integers
    public int add(int a, int b, int c) {
        calculationCount++;
        return a + b + c;
    }

    // Overload 3: add two decimals (double)
    public double add(double a, double b) {
        calculationCount++;
        return a + b;
    }

    // Overload 4: add three decimals
    public double add(double a, double b, double c) {
        calculationCount++;
        return a + b + c;
    }

    // Overload 5: add an int and a double (mixed types)
    public double add(int a, double b) {
        calculationCount++;
        return a + b;
    }

    // Static method to check how many calculations have been done
    public static int getCalculationCount() {
        return calculationCount;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Integer addition (2 args): " + calc.add(5, 10));
        System.out.println("Integer addition (3 args): " + calc.add(5, 10, 15));
        System.out.println("Decimal addition (2 args): " + calc.add(2.5, 3.7));
        System.out.println("Decimal addition (3 args): " + calc.add(1.1, 2.2, 3.3));
        System.out.println("Mixed addition (int+double): " + calc.add(5, 2.5));

        // Using a second instance to show the counter is shared (static)
        Calculator calc2 = new Calculator();
        calc2.add(100, 200);

        System.out.println("\nTotal calculations performed: " + Calculator.getCalculationCount());
    }
}