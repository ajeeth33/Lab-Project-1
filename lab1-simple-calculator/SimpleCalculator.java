import java.util.Scanner;

public class SimpleCalculator {

    private double screenValue = 0.0;
    private String lastOperator = "";

    public void processNumber(double number) {
        if (lastOperator.equals("")) {
            screenValue = number;
        } else {
            calculate(number);
            lastOperator = "";
        }
        System.out.println("Screen: " + screenValue);
    }

    public void processOperator(String op) {
        lastOperator = op;
        System.out.println("Screen: " + screenValue);
    }

    private void calculate(double number) {
        switch (lastOperator) {
            case "+":
                screenValue += number;
                break;
            case "-":
                screenValue -= number;
                break;
            case "*":
                screenValue *= number;
                break;
            case "/":
                if (number != 0) {
                    screenValue /= number;
                } else {
                    System.out.println("Error: Division by zero");
                    screenValue = 0;
                }
                break;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SimpleCalculator calc = new SimpleCalculator();

        System.out.println("Simple Calculator");
        System.out.println("Enter numbers or operators (+ - * / =)");
        System.out.println("Type 'exit' to quit");

        while (true) {
            System.out.print("> ");
            String userInput = input.nextLine();

            if (userInput.equalsIgnoreCase("exit")) {
                System.out.println("Calculator closed.");
                break;
            }

            try {
                double num = Double.parseDouble(userInput);
                calc.processNumber(num);
            } catch (NumberFormatException e) {
                if (userInput.matches("[+\\-*/=]")) {
                    calc.processOperator(userInput);
                } else {
                    System.out.println("Invalid input");
                }
            }
        }

        input.close();
    }
}
