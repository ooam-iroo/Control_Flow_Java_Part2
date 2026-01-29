import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        int firsNum, secondNum, template;

        while (true) {
            System.out.print("Enter first number: ");
            firsNum = scanner.nextInt();

            System.out.print("Enter second number: ");
            secondNum = scanner.nextInt();

            template = firsNum;
            firsNum = secondNum;
            secondNum = template;

            System.out.println("\nThe first number: " + firsNum + "\nThe second number: " + secondNum);

            System.out.println("----------------");
        }
    }
}
