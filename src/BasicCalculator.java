import java.util.Scanner;
public class BasicCalculator {public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter first number");
    int num1=scanner.nextInt();
    System.out.println("Enter second number");
    int num2=scanner.nextInt();
    System.out.println("Enter desire operation(+,-,*,/)");
    String operation=scanner.next();
    int result;
    switch (operation) {
        case "+":
        result=num1+num2;
        System.out.println("Result: " + result);
        break;
        case "-":
        result=num1-num2;
        System.out.println("Result: " + result);
        break;
        case "*":
        result=num1*num2;
        System.out.println("Result: " + result);
        break; 
        case "/":
        result=num1/num2;
        System.out.println("Result: " + result);
        break;

    default:
    System.out.println("invalid: plz Enter +,-,*,/");

    }
scanner.close();
}
}