import java.util.Scanner;

// Create an interface Calculator with the required methods[span_0](start_span)[span_0](end_span)
interface Calculator {
    void add();
    void subtract();
    void multiply();
    void divide();
}

// Create a class Arithmetic that implements the Calculator interface[span_1](start_span)[span_1](end_span)
class Arithmetic implements Calculator {
    // Declare two integer variables (a and b)[span_2](start_span)[span_2](end_span)
    int a, b;

    // Constructor to take the values of a and b from the user[span_3](start_span)[span_3](end_span)
    public Arithmetic() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter value for a: ");
        a = scanner.nextInt();
        System.out.print("Enter value for b: ");
        b = scanner.nextInt();
    }

    // Implement the add() method to calculate and display the sum[span_4](start_span)[span_4](end_span)
    @Override
    public void add() {
        System.out.println("Addition (a + b): " + (a + b));
    }

    // Implement the subtract() method to calculate and display the difference[span_5](start_span)[span_5](end_span)
    @Override
    public void subtract() {
        System.out.println("Subtraction (a - b): " + (a - b));
    }

    // Implement the multiply() method to calculate and display the product[span_6](start_span)[span_6](end_span)
    @Override
    public void multiply() {
        System.out.println("Multiplication (a * b): " + (a * b));
    }

    // Implement the divide() method to check if b is non-zero, then calculate and display a/b[span_7](start_span)[span_7](end_span)
    @Override
    public void divide() {
        if (b != 0) {
            System.out.println("Division (a / b): " + ((double) a / b));
        } else {
            System.out.println("Division by zero is not allowed.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Arithmetic calc = new Arithmetic();
        calc.add();
        calc.subtract();
        calc.multiply();
        calc.divide();
    }
}
